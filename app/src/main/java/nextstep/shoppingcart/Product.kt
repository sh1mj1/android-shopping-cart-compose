package nextstep.shoppingcart

data class Product(
    val id: Int = -1,
    val title: String,
    val imageUrl: String,
    val price: Int,
)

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
