package com.example.data

import androidx.compose.ui.graphics.Color

data class WorkItem(
    val id: String,
    val title: String,
    val author: String,
    val year: Int? = null,
    val genres: List<String> = emptyList(),
    val blurb: String = "",
    val paletteStart: Color = Color(0xFF2F3A4A),
    val paletteEnd: Color = Color(0xFF0E1116),
    val coverUrl: String = "",
    val isClassic: Boolean = true
)

data class WorkShelf(
    val id: String,
    val label: String,
    val works: List<WorkItem>
)

object LiteratureCatalog {

    val classics: List<WorkItem> = listOf(
        WorkItem("pride-and-prejudice", "Pride and Prejudice", "Jane Austen", 1813, listOf("Romance", "Classics"), "Elizabeth Bennet and the proud Mr. Darcy trade barbs and misjudgments before love gets the last word.", Color(0xFF8C3B52), Color(0xFF2A1220)),
        WorkItem("emma", "Emma", "Jane Austen", 1815, listOf("Romance", "Classics"), "A clever young matchmaker meddles in everyone's love life — and nearly misses her own.", Color(0xFFA1653F), Color(0xFF2B1A12)),
        WorkItem("sense-and-sensibility", "Sense and Sensibility", "Jane Austen", 1811, listOf("Romance"), "Two sisters, one ruled by feeling and one by prudence, learn what love asks of each.", Color(0xFF7D6B3F), Color(0xFF1F1C12)),
        WorkItem("persuasion", "Persuasion", "Jane Austen", 1817, listOf("Romance"), "Years after refusing a sailor's proposal, Anne Elliot meets him again — now wealthy and still hurt.", Color(0xFF5B6A8C), Color(0xFF141A28)),
        WorkItem("jane-eyre", "Jane Eyre", "Charlotte Brontë", 1847, listOf("Romance", "Classics"), "An orphaned governess guards her independence and uncovers the secret hidden in Thornfield Hall.", Color(0xFF6B2F3A), Color(0xFF1A0D12)),
        WorkItem("wuthering-heights", "Wuthering Heights", "Emily Brontë", 1847, listOf("Romance", "Horror"), "Heathcliff and Catherine's love scorches everyone it touches across two moorswept generations.", Color(0xFF4A5560), Color(0xFF101418)),
        WorkItem("anna-karenina", "Anna Karenina", "Leo Tolstoy", 1878, listOf("Romance", "Classics"), "A society wife risks everything for passion in Tolstoy's vast portrait of family and desire.", Color(0xFF7A3F4F), Color(0xFF1D1015)),
        WorkItem("the-count-of-monte-cristo", "The Count of Monte Cristo", "Alexandre Dumas", 1844, listOf("Adventure", "Mystery", "Classics"), "Betrayed and imprisoned, Edmond Dantès escapes and returns as a mysterious count with a plan.", Color(0xFF2F5B6B), Color(0xFF0D1A1F)),
        WorkItem("the-three-musketeers", "The Three Musketeers", "Alexandre Dumas", 1844, listOf("Adventure", "Classics"), "A hot-headed youth joins three legendary swordsmen for swashbuckling intrigue at the French court.", Color(0xFF3C5A8A), Color(0xFF101828)),
        WorkItem("moby-dick", "Moby-Dick", "Herman Melville", 1851, listOf("Adventure", "Classics"), "Ishmael sails aboard the Pequod under Captain Ahab's relentless hunt for the white whale.", Color(0xFF1F4B5F), Color(0xFF08151C)),
        WorkItem("treasure-island", "Treasure Island", "Robert Louis Stevenson", 1883, listOf("Adventure"), "A map, a mutinous crew and Long John Silver — the pirate adventure that defined them all.", Color(0xFF7A5B2A), Color(0xFF20180A)),
        WorkItem("the-jungle-book", "The Jungle Book", "Rudyard Kipling", 1894, listOf("Adventure"), "Mowgli grows up among wolves and learns the law of the jungle from Baloo and Bagheera.", Color(0xFF3F6B3A), Color(0xFF101C0E)),
        WorkItem("the-call-of-the-wild", "The Call of the Wild", "Jack London", 1903, listOf("Adventure"), "Stolen from his home, a gentle dog is forged into a sled leader in the frozen Klondike.", Color(0xFF4F6B7A), Color(0xFF121A20)),
        WorkItem("the-adventures-of-tom-sawyer", "The Adventures of Tom Sawyer", "Mark Twain", 1876, listOf("Adventure"), "Whitewashed fences, hidden treasure and a graveyard secret along the Mississippi.", Color(0xFF8A6A3A), Color(0xFF221A0D)),
        WorkItem("adventures-of-huckleberry-finn", "Adventures of Huckleberry Finn", "Mark Twain", 1884, listOf("Adventure", "Classics"), "Huck and the runaway Jim raft down the Mississippi toward freedom — and a conscience.", Color(0xFF3A6A7A), Color(0xFF0F1C20)),
        WorkItem("twenty-thousand-leagues", "Twenty Thousand Leagues Under the Sea", "Jules Verne", 1870, listOf("Science Fiction", "Adventure"), "Captain Nemo's submarine Nautilus carries three captives through the wonders of the deep.", Color(0xFF1F5F7A), Color(0xFF07161D)),
        WorkItem("around-the-world-in-eighty-days", "Around the World in Eighty Days", "Jules Verne", 1873, listOf("Adventure"), "Phileas Fogg wagers his fortune that he can circle the globe in eighty days.", Color(0xFF8A5A2A), Color(0xFF241509)),
        WorkItem("the-time-machine", "The Time Machine", "H. G. Wells", 1895, listOf("Science Fiction"), "A Victorian inventor travels to the year 802,701 and finds humanity split in two.", Color(0xFF5A3F7A), Color(0xFF150F1D)),
        WorkItem("the-war-of-the-worlds", "The War of the Worlds", "H. G. Wells", 1898, listOf("Science Fiction"), "Martian machines rise from craters outside London and the British Empire begins to fall.", Color(0xFF7A3A2A), Color(0xFF1D0D09)),
        WorkItem("frankenstein", "Frankenstein", "Mary Shelley", 1818, listOf("Horror", "Science Fiction", "Classics"), "A young scientist gives life to a creature he cannot love — and cannot escape.", Color(0xFF3F6B5A), Color(0xFF0F1A15)),
        WorkItem("dracula", "Dracula", "Bram Stoker", 1897, listOf("Horror", "Classics"), "Letters and diaries trace the count's voyage from Transylvania to the streets of London.", Color(0xFF6B1F2A), Color(0xFF150608)),
        WorkItem("the-picture-of-dorian-gray", "The Picture of Dorian Gray", "Oscar Wilde", 1890, listOf("Horror", "Classics"), "A beautiful young man stays flawless while his portrait rots with every sin.", Color(0xFF5F4A7A), Color(0xFF161020)),
        WorkItem("dr-jekyll-and-mr-hyde", "Dr. Jekyll and Mr. Hyde", "Robert Louis Stevenson", 1886, listOf("Horror", "Mystery"), "A London lawyer investigates the cruel stranger who holds a hold over his friend Dr. Jekyll.", Color(0xFF4A4F5A), Color(0xFF0F1013)),
        WorkItem("the-turn-of-the-screw", "The Turn of the Screw", "Henry James", 1898, listOf("Horror"), "A governess alone with two children suspects something is watching from the tower.", Color(0xFF3F4A5A), Color(0xFF0E1116)),
        WorkItem("carmilla", "Carmilla", "Sheridan Le Fanu", 1872, listOf("Horror", "Short"), "A lonely girl in a schloss takes in a charming guest who never appears by daylight.", Color(0xFF6B2F4A), Color(0xFF1A0C14)),
        WorkItem("the-yellow-wallpaper", "The Yellow Wallpaper", "Charlotte Perkins Gilman", 1892, listOf("Horror", "Short"), "Confined to a nursery room, a new mother becomes obsessed with its peeling wallpaper.", Color(0xFF7A6A2A), Color(0xFF1E1A0A)),
        WorkItem("the-legend-of-sleepy-hollow", "The Legend of Sleepy Hollow", "Washington Irving", 1820, listOf("Horror", "Short"), "Schoolmaster Ichabod Crane meets the headless rider of a quiet Hudson Valley village.", Color(0xFF5A4A2A), Color(0xFF17130B)),
        WorkItem("the-adventures-of-sherlock-holmes", "The Adventures of Sherlock Holmes", "Arthur Conan Doyle", 1892, listOf("Mystery"), "Twelve cases from Baker Street, told by Dr. Watson and solved by the world's greatest detective.", Color(0xFF2F4A5F), Color(0xFF0B1318)),
        WorkItem("the-hound-of-the-baskervilles", "The Hound of the Baskervilles", "Arthur Conan Doyle", 1902, listOf("Mystery", "Horror"), "A family curse, a fogbound moor and the footprint of an enormous hound.", Color(0xFF3A5A4A), Color(0xFF0D1713)),
        WorkItem("a-study-in-scarlet", "A Study in Scarlet", "Arthur Conan Doyle", 1887, listOf("Mystery"), "The first meeting of Holmes and Watson, and a murder that points back across the Atlantic.", Color(0xFF6B3A3A), Color(0xFF1A0D0D)),
        WorkItem("the-moonstone", "The Moonstone", "Wilkie Collins", 1868, listOf("Mystery"), "A cursed Indian diamond vanishes from an English country house on a birthday night.", Color(0xFF3A5F6B), Color(0xFF0D161A)),
        WorkItem("the-woman-in-white", "The Woman in White", "Wilkie Collins", 1859, listOf("Mystery"), "A midnight encounter on a London road unravels a conspiracy of identity and inheritance.", Color(0xFF5A5F6B), Color(0xFF12141A)),
        WorkItem("the-mysterious-affair-at-styles", "The Mysterious Affair at Styles", "Agatha Christie", 1920, listOf("Mystery"), "Hercule Poirot's first case: a poisoned heiress and a household full of motives.", Color(0xFF4A3A5F), Color(0xFF120E17)),
        WorkItem("the-secret-adversary", "The Secret Adversary", "Agatha Christie", 1922, listOf("Mystery"), "Two broke young adventurers stumble onto a missing treaty and a hidden enemy.", Color(0xFF2F5A5A), Color(0xFF0B1717)),
        WorkItem("crime-and-punishment", "Crime and Punishment", "Fyodor Dostoevsky", 1866, listOf("Classics"), "A student murders a pawnbroker to prove a theory and is hunted by his own conscience.", Color(0xFF5F3A3A), Color(0xFF150D0D)),
        WorkItem("great-expectations", "Great Expectations", "Charles Dickens", 1861, listOf("Classics"), "An orphan blacksmith's boy is raised up by a mysterious fortune — and learns what it costs.", Color(0xFF4A5F3A), Color(0xFF11180D)),
        WorkItem("a-tale-of-two-cities", "A Tale of Two Cities", "Charles Dickens", 1859, listOf("Classics"), "Love and sacrifice between London and revolutionary Paris.", Color(0xFF6B2F3A), Color(0xFF190C10)),
        WorkItem("the-scarlet-letter", "The Scarlet Letter", "Nathaniel Hawthorne", 1850, listOf("Classics"), "Hester Prynne wears her sin in plain sight in a stern Puritan settlement.", Color(0xFF7A2A3A), Color(0xFF1C0A0E)),
        WorkItem("little-women", "Little Women", "Louisa May Alcott", 1868, listOf("Classics"), "The four March sisters come of age through war, ambition and sisterhood.", Color(0xFF8A5A4A), Color(0xFF22150F)),
        WorkItem("the-secret-garden", "The Secret Garden", "Frances Hodgson Burnett", 1911, listOf("Classics"), "A sour orphan discovers a walled garden and brings it — and herself — back to life.", Color(0xFF3F6B4A), Color(0xFF0F1A12)),
        WorkItem("alice-in-wonderland", "Alice's Adventures in Wonderland", "Lewis Carroll", 1865, listOf("Fantasy", "Classics"), "Down the rabbit hole after a white rabbit, into a world of riddles and unreasonable queens.", Color(0xFF5A3A7A), Color(0xFF150E1D)),
        WorkItem("through-the-looking-glass", "Through the Looking-Glass", "Lewis Carroll", 1871, listOf("Fantasy"), "Alice steps through a mirror into a land laid out like a giant chessboard.", Color(0xFF3A4A7A), Color(0xFF0E1220)),
        WorkItem("the-wonderful-wizard-of-oz", "The Wonderful Wizard of Oz", "L. Frank Baum", 1900, listOf("Fantasy"), "A cyclone drops Dorothy in Oz, where a yellow brick road leads to a very ordinary wizard.", Color(0xFF2F6B5A), Color(0xFF0B1A15)),
        WorkItem("peter-pan", "Peter Pan", "J. M. Barrie", 1911, listOf("Fantasy"), "The boy who never grew up flies the Darling children to Neverland.", Color(0xFF2F5A7A), Color(0xFF0B161F)),
        WorkItem("the-wind-in-the-willows", "The Wind in the Willows", "Kenneth Grahame", 1908, listOf("Fantasy"), "Mole, Rat, Badger and the reckless Mr. Toad on the riverbank.", Color(0xFF4A6B3A), Color(0xFF121A0E)),
        WorkItem("leaves-of-grass", "Leaves of Grass", "Walt Whitman", 1855, listOf("Poetry"), "Whitman's sprawling, democratic song of the self and of America.", Color(0xFF4A6B5A), Color(0xFF111A15)),
        WorkItem("poems-of-emily-dickinson", "Poems", "Emily Dickinson", 1890, listOf("Poetry"), "Short, slant-rhymed poems from a poet who published almost nothing in her lifetime.", Color(0xFF6B5A4A), Color(0xFF1A1510)),
        WorkItem("songs-of-innocence-and-experience", "Songs of Innocence and of Experience", "William Blake", 1794, listOf("Poetry"), "Blake's paired songs of childhood and its opposite, the two contrary states of the soul.", Color(0xFF7A4A3A), Color(0xFF1E100C)),
        WorkItem("the-raven-and-other-poems", "The Raven and Other Poems", "Edgar Allan Poe", 1845, listOf("Poetry", "Horror"), "The midnight raven, the lost Lenore, and Poe's darkest verse.", Color(0xFF3A3A4A), Color(0xFF0D0D12)),
        WorkItem("walden", "Walden", "Henry David Thoreau", 1854, listOf("Non-Fiction"), "Two years alone in a cabin by a pond, and a case for living deliberately.", Color(0xFF3F5F3A), Color(0xFF101A0E)),
        WorkItem("narrative-of-the-life-of-frederick-douglass", "Narrative of the Life of Frederick Douglass", "Frederick Douglass", 1845, listOf("Non-Fiction", "Classics"), "Douglass's own account of enslavement, resistance and the road to freedom.", Color(0xFF5F3F2A), Color(0xFF170F0A)),
        WorkItem("the-souls-of-black-folk", "The Souls of Black Folk", "W. E. B. Du Bois", 1903, listOf("Non-Fiction"), "Essays on race, double consciousness and the promise of the twentieth century.", Color(0xFF3A4A5F), Color(0xFF0E1218)),
        WorkItem("the-metamorphosis", "The Metamorphosis", "Franz Kafka", 1915, listOf("Classics", "Short"), "Gregor Samsa wakes to find himself transformed into a monstrous insect.", Color(0xFF5A5A3A), Color(0xFF14140E))
    )

    private val classicById: Map<String, WorkItem> = classics.associateBy { it.id }

    val featured: WorkItem = classicById.getValue("dracula")

    fun findClassic(id: String): WorkItem? = classicById[id]

    private val trendingIds = listOf(
        "dracula", "pride-and-prejudice", "the-adventures-of-sherlock-holmes", "frankenstein",
        "moby-dick", "the-time-machine", "jane-eyre", "the-count-of-monte-cristo",
        "the-picture-of-dorian-gray", "alice-in-wonderland", "the-hound-of-the-baskervilles",
        "crime-and-punishment"
    )

    val classicShelves: List<WorkShelf> by lazy {
        listOf(
            WorkShelf("trending", "Trending Now", trendingIds.mapNotNull { classicById[it] }),
            WorkShelf("romance", "Romance", classics.filter { "Romance" in it.genres }),
            WorkShelf("mystery", "Mystery & Crime", classics.filter { "Mystery" in it.genres }),
            WorkShelf("fantasy-adventure", "Fantasy & Adventure", classics.filter { "Fantasy" in it.genres || "Adventure" in it.genres }),
            WorkShelf("horror", "Horror & Gothic", classics.filter { "Horror" in it.genres }),
            WorkShelf("scifi", "Science Fiction", classics.filter { "Science Fiction" in it.genres }),
            WorkShelf("poetry", "Poetry", classics.filter { "Poetry" in it.genres }),
            WorkShelf("classics", "Classics & Literature", classics.filter { "Classics" in it.genres }),
            WorkShelf("nonfiction", "Non-Fiction & Memoir", classics.filter { "Non-Fiction" in it.genres }),
            WorkShelf("short", "Short Reads", classics.filter { "Short" in it.genres })
        ).filter { it.works.isNotEmpty() }
    }
}
