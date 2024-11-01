# Lazy 컴포넌트

If you need to display a large number of items (or a list of an unknown length), using a layout such as Column can cause
performance issues, since all the items will be composed and laid out whether or not they are visible.

Compose provides a set of components which only compose and lay out items which are visible in the component’s viewport.
These components include LazyColumn and LazyRow.

Note: If you've used the RecyclerView widget, these components follow the same set of principles.

As the name suggests, the difference between LazyColumn and LazyRow is the orientation in which they lay out their items
and scroll. LazyColumn produces a vertically scrolling list, and LazyRow produces a horizontally scrolling list.

The Lazy components are different to most layouts in Compose. Instead of accepting a @Composable content block
parameter, allowing apps to directly emit composables, the Lazy components provide a LazyListScope.() block. This
LazyListScope block offers a DSL which allows apps to describe the item contents. The Lazy component is then responsible
for adding the each item’s content as required by the layout and scroll position.

만약 많은 수의 아이템들을 보여줘야 한다면, Column과 같은 레이아웃을 사용하는 것은 성능 이슈를 일으킬 수 있습니다.
왜냐하면 모든 아이템들이 보이는지 여부와 상관없이 구성되고 배치되기 때문입니다.

Compose는 컴포넌트들을 제공하는데, 이 컴포넌트들은 컴포넌트의 뷰포트에 보이는 아이템들만 구성하고 배치합니다.
이러한 컴포넌트들은 LazyColumn과 LazyRow를 포함합니다.

이러한 컴포넌트들은 RecyclerView 위젯과 동일한 원칙을 따릅니다.
[VerticalScrollableComponent.kt](VerticalScrollableComponent.kt) 는 뷰를 구성하는 순간에 모든 아이템을 구성하고 배치합니다.
[LazyColumnItemsScrollableComponent.kt](LazyColumnItemsScrollableComponent.kt) 는 뷰포트에 보이는 아이템만 구성하고 배치합니다.
[LazyVerticalGridComponent.kt](LazyVerticalGridComponent.kt) 는 LazyColumn과 유사하지만, 그리드 형태로 아이템을 배치합니다.

단순히 제공된 리스트를 생성하는 것 뿐만 아니라 단일 항목, 정해진 수의 항목 등을 보여줄 수 있는 DSL도 제공한다.

```kotlin
LazyColumn {
    // Add a single item
    item {
        Text(text = "First item")
    }

    // Add 5 items
    items(5) { index ->
        Text(text = "Item: $index")
    }

    // Add another single item
    item {
        Text(text = "Last item")
    }
}

```

# Scaffold

한국말로 직역하면 건물의 구조물이라는 뜻이다. Compose에서는 Material Design의 Scaffold를 의미한다.

[ScaffoldExample.kt](ScaffoldExample.kt)

위 코드에서 Scaffold 컴포넌트는 innerPadding을 제공한다. 이는 Scaffold의 내부 컨텐츠에 대한 padding을 제공한다.
innerPadding은 Scaffold가 차지하는 영역을 계산하여 TopAppBar, BottomAppBar 같은 요소들로 인해 내부 콘텐츠가 겹치지 않도록 필요한 패딩을 제공합니다.
이를 통해 내부 콘텐츠는 Scaffold의 고정 UI 요소들과의 시각적 구분이 명확해지며, 가독성 및 UI 정렬을 개선할 수 있습니다.

## TopBar

[SmallTopAppBarExample.kt](SmallTopAppBarExample.kt)
[CenterAlignedTopAppBarExample.kt](CenterAlignedTopAppBarExample.kt)
[MediumTopAppBarExample.kt](MediumTopAppBarExample.kt)

[상세 공식 문서](https://developer.android.com/develop/ui/compose/components/app-bars)

바텀도 가능
behavior 를 통해 쉽게 xml 에서의 coordinator layout을 구현할 수 있다.


# Spacer
[ProductDetailScreen.kt](..%2FProductDetailScreen.kt)
Spacer(modifier = Modifier.weight(1f)): Spacer에 weight(1f)을 주어 남은 공간을 모두 채우도록 설정합니다. 
이렇게 하면 Button이 Column의 가장 하단에 고정됩니다.