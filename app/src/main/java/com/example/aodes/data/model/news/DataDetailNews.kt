package com.example.aodes.data.model.news

data class DataDetailNews(
    val position: Int,
    val type: String,

)


//Коротко: автоматически “нормально” — никак.
//Чуть длиннее: Union без дискриминатора всегда превращается в ручную логику на клиенте. Это не ты кривой, это реальность.
//
//Теперь спокойно разберём, что происходит и как сделать правильно, без шаманства.
//
//Что у тебя сейчас по факту
//
//JSON прилетает примерно такой:
//
//{
//    "position": 3,
//    "type": "paragraph",
//    "data": {
//    "text": "Команда путешественников..."
//}
//}
//
//
//А иногда:
//
//{
//    "position": 6,
//    "type": "image",
//    "data": {
//    "url": "test"
//}
//}
//
//
//На backend:
//
//type — дискриминатор
//
//data — динамическая форма
//
//На frontend (Kotlin):
//
//data class не умеет Union
//
//Gson / Moshi / Kotlinx не телепаты
//
//И вот тут люди обычно начинают злиться на жизнь.
//
//❗ Главная мысль
//
//type и data НЕ могут автоматически превратиться в разные data class без явной логики.
//
//Поэтому есть два нормальных варианта. Один правильный, второй терпимый.
//
//✅ Вариант 1. Правильный (рекомендую)
//1️⃣ Общая модель блока
//data class NewsBlockDto(
//    val position: Int,
//    val type: BlockType,
//    val data: JsonElement
//)
//
//
//(для Moshi/Gson, для kotlinx.serialization будет JsonElement тоже)
//
//2️⃣ Отдельные data class под data
//data class TitleBlockData(
//    val text: String,
//    val level: Int
//)
//
//data class ParagraphBlockData(
//    val text: String
//)
//
//data class ImageBlockData(
//    val url: String
//)
//
//data class ListBlockData(
//    val items: List<String>
//)
//
//data class CarouselBlockData(
//    val images: List<String>
//)
//
//3️⃣ Маппинг по type
//fun NewsBlockDto.toUiModel(): NewsBlock {
//    return when (type) {
//        BlockType.TITLE ->
//            NewsBlock.Title(position, data.decode<TitleBlockData>())
//
//        BlockType.PARAGRAPH ->
//            NewsBlock.Paragraph(position, data.decode<ParagraphBlockData>())
//
//        BlockType.IMAGE ->
//            NewsBlock.Image(position, data.decode<ImageBlockData>())
//
//        BlockType.LIST ->
//            NewsBlock.List(position, data.decode<ListBlockData>())
//
//        BlockType.CAROUSEL ->
//            NewsBlock.Carousel(position, data.decode<CarouselBlockData>())
//    }
//}
//
//
//(где decode<T>() — твой adapter / moshi / kotlinx)
//
//4️⃣ Sealed class для UI
//sealed class NewsBlock {
//    data class Title(val position: Int, val data: TitleBlockData) : NewsBlock()
//    data class Paragraph(val position: Int, val data: ParagraphBlockData) : NewsBlock()
//    data class Image(val position: Int, val data: ImageBlockData) : NewsBlock()
//    data class List(val position: Int, val data: ListBlockData) : NewsBlock()
//    data class Carousel(val position: Int, val data: CarouselBlockData) : NewsBlock()
//}
//
//
//И дальше:
//
//RecyclerView
//
//getItemViewType
//
//when(block)
//
//Без боли. Без reflection. Без ада.
//
//⚠️ Вариант 2. “Хочу всё сразу”
//
//Можно попытаться сделать polymorphic deserialization по type.
//
//Да, это возможно.
//Нет, это не стоит того, если ты не пишешь SDK.
//
//Минусы:
//
//сложная настройка
//
//хрупко
//
//плохо дебажится
//
//ломается при добавлении нового блока
//
//Почему pass в BaseBlockData — это нормально
//
//Ты раньше спрашивал “почему pass”.
//
//Ответ простой:
//
//это маркерный базовый класс
//
//нужен только для типизации и Union
//
//данных он не несёт
//
//Он существует не для данных, а для системы типов.
//
//Итог без утешений
//
//Текущая backend-модель правильная
//
//Union на сервере ≠ Union на клиенте
//
//На Android всегда нужен type → when → конкретный data class
//
//Это не костыль, это стандарт для CMS-блоков
//
//Если хочешь, следующим шагом можем:
//
//сделать DiffUtil под такие блоки
//
//или разобрать Moshi vs Kotlinx конкретно под твой кейс
//
//или показать, как это красиво в RecyclerView без if-адов
//
//Но архитектурно ты уже всё сделал верно.