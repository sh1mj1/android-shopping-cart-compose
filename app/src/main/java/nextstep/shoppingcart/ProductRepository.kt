package nextstep.shoppingcart

class ProductRepository {
    fun product(id: Int): Product =
        products.find { it.id == id }
            ?: throw IllegalArgumentException("product not found: $id")

    fun products(): List<Product> = products

    companion object {
        private val products = fakeProductItems(count = 100)
        private var instance: ProductRepository? = null

        fun instance(): ProductRepository {
            if (instance == null) {
                instance = ProductRepository()
            }
            return instance ?: throw IllegalStateException("instance is null")
        }
    }
}

fun fakeProductItems(count: Int = 100): List<Product> =
    List(count) {
        fakeProductItem(index = it)
    }

fun fakeProductItem(index: Int): Product =
    Product(
        id = index,
        title = "title$index",
        imageUrl = fakeImageUrl(index + 200),
        price = 1000 * (index + 1),
    )

fun fakeImageUrl(source: Int): String = "https://picsum.photos/$source"
