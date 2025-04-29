import korlibs.image.color.*
import korlibs.image.text.*
import korlibs.io.async.*
import korlibs.korge.input.*
import korlibs.korge.view.*
import korlibs.io.file.std.*
import korlibs.image.format.readBitmap

// Basic item class
data class InventoryItem(
    val id: String,
    val name: String,
    val icon: String
)

// Inventory singleton 
object Inventory {
    const val GRID_COLS = 4
    const val GRID_ROWS = 4
    const val SLOT_SIZE = 64.0
    const val GRID_SPACING = 5.0

    val availableItems = mapOf(
        "stake" to InventoryItem("stake", "Stake", "stake.png"),
        "saw" to InventoryItem("saw", "Saw", "saw.png"),
        "marionette" to InventoryItem("marionette", "Marionette", "marionette.png"),
        "leg" to InventoryItem("leg", "Leg", "leg.png"),
        "key" to InventoryItem("key", "Key", "key.png")
    )

    private val _items = mutableListOf<String>()
    val items: List<InventoryItem> get() = _items.mapNotNull { id -> availableItems[id] }

    fun hasItem(id: String?) : Boolean {
        return _items.contains(id)
    }

    fun addItem(itemId: String) {
        if (availableItems.containsKey(itemId) && _items.size < GRID_COLS * GRID_ROWS) {
            _items.add(itemId)
            println("Added '$itemId' to inventory")
        }
    }

    fun getItemAt(index: Int): InventoryItem? {
        return if (index < _items.size) availableItems[_items[index]] else null
    }
}

// Create inventory panel
suspend fun createInventoryView(stage: Container, onClose: () -> Unit): Container {
    val container = Container()
    val viewWidth = stage.width.toDouble()
    val viewHeight = stage.height.toDouble()

    val panelWidth = (Inventory.SLOT_SIZE + Inventory.GRID_SPACING) * Inventory.GRID_COLS + Inventory.GRID_SPACING * 2.0
    val panelHeight = (Inventory.SLOT_SIZE + Inventory.GRID_SPACING) * Inventory.GRID_ROWS + Inventory.GRID_SPACING * 2.0 + 40.0
    val panelX = (viewWidth - panelWidth) / 2.0
    val panelY = (viewHeight - panelHeight) / 2.0

    // Panel border and background
    container.solidRect(panelWidth + 4.0, panelHeight + 4.0, Colors["#8B4513"]) {
        position(panelX - 2.0, panelY - 2.0)
    }

    container.solidRect(panelWidth, panelHeight, Colors["#333333"]) {
        position(panelX, panelY)
    }

    // Inventory grid
    container.container {
        position(panelX + Inventory.GRID_SPACING, panelY + Inventory.GRID_SPACING)

        for (row in 0 until Inventory.GRID_ROWS) {
            for (col in 0 until Inventory.GRID_COLS) {
                val slotX = col * (Inventory.SLOT_SIZE + Inventory.GRID_SPACING)
                val slotY = row * (Inventory.SLOT_SIZE + Inventory.GRID_SPACING)

                solidRect(Inventory.SLOT_SIZE, Inventory.SLOT_SIZE, Colors["#222222"]) {
                    position(slotX, slotY)
                }

                val itemIndex = row * Inventory.GRID_COLS + col
                val item = Inventory.getItemAt(itemIndex)

                if (item != null) {
                    container {
                        position(slotX, slotY)
                        stage.stage?.views?.launchAsap {
                            val bitmap = resourcesVfs[item.icon].readBitmap()
                            image(bitmap) {
                                size(Inventory.SLOT_SIZE * 0.7, Inventory.SLOT_SIZE * 0.5)
                                position(Inventory.SLOT_SIZE * 0.15, Inventory.SLOT_SIZE * 0.15)
                            }
                        }

                        text(item.name, textSize = 12.0, fill = Colors.WHITE) {
                            position(Inventory.SLOT_SIZE / 2.0, Inventory.SLOT_SIZE - 10.0)
                            alignment = TextAlignment.CENTER
                        }
                    }
                }
            }
        }
    }

    // Close button
    container.container {
        position(panelX + panelWidth - 30.0, panelY + 10.0)

        stage.stage?.views?.launchAsap {
            val closeButtonBitmap = resourcesVfs["Close.png"].readBitmap()
            image(closeButtonBitmap) {
                size(30.0, 30.0)
            }
        }

        onClick { onClose() }
    }
    return container
}

// Create inventory button
fun Container.addInventoryButton(stage: Stage?): View {
    var inventoryView: Container? = null
    val buttonSize = 90.0

    return container {
        position(this@addInventoryButton.width - buttonSize - 10.0, -120.0)

        container {
            stage?.views?.launchAsap {
                val buttonBitmap = resourcesVfs["Inventory.png"].readBitmap()
                image(buttonBitmap) {
                    size(buttonSize, buttonSize)
                }

                text("${Inventory.items.size}", textSize = 16.0, fill = Colors.WHITE) {
                    position(buttonSize * 0.8, buttonSize * 0.3)
                    alignment = TextAlignment.CENTER
                }
            }

            text("INVENTORY", textSize = 14.0, fill = Colors.WHITE) {
                position(buttonSize / 2, buttonSize + 15.0)
                alignment = TextAlignment.CENTER
            }
        }

        onClick {
            if (inventoryView == null) {
                stage?.views?.launchAsap {
                    val container = this@addInventoryButton.stage
                    if (container != null) {
                        inventoryView = createInventoryView(container) {
                            inventoryView?.removeFromParent()
                            inventoryView = null
                        }
                        container.addChild(inventoryView!!)
                    }
                }
            }
        }
    }
}

// Create collectible item
fun Container.createCollectibleItem(x: Double, y: Double, itemId: String, onCollect: () -> Unit = {}): Container {
    val item = Inventory.availableItems[itemId] ?: return container()
    val itemWidth = 65.0
    val itemHeight = 85.0

    return container {
        position(x, y)
        visible = false
        solidRect(itemWidth + 4.0, itemHeight + 4.0, Colors.GOLD)
        solidRect(itemWidth, itemHeight, Colors["#333333"]) {
            position(2.0, 2.0)
            alpha = 0.8
        }

        this.stage?.views?.launchAsap {
            val bitmap = resourcesVfs[item.icon].readBitmap()
            image(bitmap) {
                size(itemWidth * 0.7, itemHeight * 0.5)
                position(itemWidth * 0.15, itemHeight * 0.2)
            }
        }

        container {
            /*
            solidRect(itemWidth, itemHeight * 0.3, Colors["#222222"]) {
                position(0, itemHeight * 0.7)
                alpha = 0.7
            }
            */
            text(item.name, textSize = 14.0, fill = Colors.WHITE) {
                position(itemWidth * 0.5, itemHeight * 0.05)
                alignment = TextAlignment.CENTER
            }
            /*
            text("TAKE", textSize = 12.0, fill = Colors.YELLOW) {
                position(itemWidth * 0.5, itemHeight * 0.2)
                alignment = TextAlignment.CENTER
            }
            */
            position(0, itemHeight * 0.7)
        }

        onClick {
            Inventory.addItem(itemId)
            onCollect()
            this.removeFromParent()
        }
    }
} 
