// Curated public-domain literature shown on the WaveWeaver home page.
// Each work gets its own typographic cover palette, so no external images are needed.
export const CLASSICS = [
  { id: "pride-and-prejudice", title: "Pride and Prejudice", author: "Jane Austen", year: 1813, genres: ["Romance", "Classics"], palette: ["#8c3b52", "#2a1220"], blurb: "Elizabeth Bennet and the proud Mr. Darcy trade barbs and misjudgments before love gets the last word." },
  { id: "emma", title: "Emma", author: "Jane Austen", year: 1815, genres: ["Romance", "Classics"], palette: ["#a1653f", "#2b1a12"], blurb: "A clever young matchmaker meddles in everyone's love life — and nearly misses her own." },
  { id: "sense-and-sensibility", title: "Sense and Sensibility", author: "Jane Austen", year: 1811, genres: ["Romance"], palette: ["#7d6b3f", "#1f1c12"], blurb: "Two sisters, one ruled by feeling and one by prudence, learn what love asks of each." },
  { id: "persuasion", title: "Persuasion", author: "Jane Austen", year: 1817, genres: ["Romance"], palette: ["#5b6a8c", "#141a28"], blurb: "Years after refusing a sailor's proposal, Anne Elliot meets him again — now wealthy and still hurt." },
  { id: "jane-eyre", title: "Jane Eyre", author: "Charlotte Brontë", year: 1847, genres: ["Romance", "Classics"], palette: ["#6b2f3a", "#1a0d12"], blurb: "An orphaned governess guards her independence and uncovers the secret hidden in Thornfield Hall." },
  { id: "wuthering-heights", title: "Wuthering Heights", author: "Emily Brontë", year: 1847, genres: ["Romance", "Horror"], palette: ["#4a5560", "#101418"], blurb: "Heathcliff and Catherine's love scorches everyone it touches across two moorswept generations." },
  { id: "anna-karenina", title: "Anna Karenina", author: "Leo Tolstoy", year: 1878, genres: ["Romance", "Classics"], palette: ["#7a3f4f", "#1d1015"], blurb: "A society wife risks everything for passion in Tolstoy's vast portrait of family and desire." },
  { id: "the-count-of-monte-cristo", title: "The Count of Monte Cristo", author: "Alexandre Dumas", year: 1844, genres: ["Adventure", "Mystery", "Classics"], palette: ["#2f5b6b", "#0d1a1f"], blurb: "Betrayed and imprisoned, Edmond Dantès escapes and returns as a mysterious count with a plan." },
  { id: "the-three-musketeers", title: "The Three Musketeers", author: "Alexandre Dumas", year: 1844, genres: ["Adventure", "Classics"], palette: ["#3c5a8a", "#101828"], blurb: "A hot-headed youth joins three legendary swordsmen for swashbuckling intrigue at the French court." },
  { id: "moby-dick", title: "Moby-Dick", author: "Herman Melville", year: 1851, genres: ["Adventure", "Classics"], palette: ["#1f4b5f", "#08151c"], blurb: "Ishmael sails aboard the Pequod under Captain Ahab's relentless hunt for the white whale." },
  { id: "treasure-island", title: "Treasure Island", author: "Robert Louis Stevenson", year: 1883, genres: ["Adventure"], palette: ["#7a5b2a", "#20180a"], blurb: "A map, a mutinous crew and Long John Silver — the pirate adventure that defined them all." },
  { id: "the-jungle-book", title: "The Jungle Book", author: "Rudyard Kipling", year: 1894, genres: ["Adventure"], palette: ["#3f6b3a", "#101c0e"], blurb: "Mowgli grows up among wolves and learns the law of the jungle from Baloo and Bagheera." },
  { id: "the-call-of-the-wild", title: "The Call of the Wild", author: "Jack London", year: 1903, genres: ["Adventure"], palette: ["#4f6b7a", "#121a20"], blurb: "Stolen from his home, a gentle dog is forged into a sled leader in the frozen Klondike." },
  { id: "the-adventures-of-tom-sawyer", title: "The Adventures of Tom Sawyer", author: "Mark Twain", year: 1876, genres: ["Adventure"], palette: ["#8a6a3a", "#221a0d"], blurb: "Whitewashed fences, hidden treasure and a graveyard secret along the Mississippi." },
  { id: "adventures-of-huckleberry-finn", title: "Adventures of Huckleberry Finn", author: "Mark Twain", year: 1884, genres: ["Adventure", "Classics"], palette: ["#3a6a7a", "#0f1c20"], blurb: "Huck and the runaway Jim raft down the Mississippi toward freedom — and a conscience." },
  { id: "twenty-thousand-leagues", title: "Twenty Thousand Leagues Under the Sea", author: "Jules Verne", year: 1870, genres: ["Science Fiction", "Adventure"], palette: ["#1f5f7a", "#07161d"], blurb: "Captain Nemo's submarine Nautilus carries three captives through the wonders of the deep." },
  { id: "around-the-world-in-eighty-days", title: "Around the World in Eighty Days", author: "Jules Verne", year: 1873, genres: ["Adventure"], palette: ["#8a5a2a", "#241509"], blurb: "Phileas Fogg wagers his fortune that he can circle the globe in eighty days." },
  { id: "the-time-machine", title: "The Time Machine", author: "H. G. Wells", year: 1895, genres: ["Science Fiction"], palette: ["#5a3f7a", "#150f1d"], blurb: "A Victorian inventor travels to the year 802,701 and finds humanity split in two." },
  { id: "the-war-of-the-worlds", title: "The War of the Worlds", author: "H. G. Wells", year: 1898, genres: ["Science Fiction"], palette: ["#7a3a2a", "#1d0d09"], blurb: "Martian machines rise from craters outside London and the British Empire begins to fall." },
  { id: "frankenstein", title: "Frankenstein", author: "Mary Shelley", year: 1818, genres: ["Horror", "Science Fiction", "Classics"], palette: ["#3f6b5a", "#0f1a15"], blurb: "A young scientist gives life to a creature he cannot love — and cannot escape." },
  { id: "dracula", title: "Dracula", author: "Bram Stoker", year: 1897, genres: ["Horror", "Classics"], palette: ["#6b1f2a", "#150608"], blurb: "Letters and diaries trace the count's voyage from Transylvania to the streets of London." },
  { id: "the-picture-of-dorian-gray", title: "The Picture of Dorian Gray", author: "Oscar Wilde", year: 1890, genres: ["Horror", "Classics"], palette: ["#5f4a7a", "#161020"], blurb: "A beautiful young man stays flawless while his portrait rots with every sin." },
  { id: "dr-jekyll-and-mr-hyde", title: "Dr. Jekyll and Mr. Hyde", author: "Robert Louis Stevenson", year: 1886, genres: ["Horror", "Mystery"], palette: ["#4a4f5a", "#0f1013"], blurb: "A London lawyer investigates the cruel stranger who holds a hold over his friend Dr. Jekyll." },
  { id: "the-turn-of-the-screw", title: "The Turn of the Screw", author: "Henry James", year: 1898, genres: ["Horror"], palette: ["#3f4a5a", "#0e1116"], blurb: "A governess alone with two children suspects something is watching from the tower." },
  { id: "carmilla", title: "Carmilla", author: "Sheridan Le Fanu", year: 1872, genres: ["Horror", "Short"], palette: ["#6b2f4a", "#1a0c14"], blurb: "A lonely girl in a schloss takes in a charming guest who never appears by daylight." },
  { id: "the-yellow-wallpaper", title: "The Yellow Wallpaper", author: "Charlotte Perkins Gilman", year: 1892, genres: ["Horror", "Short"], palette: ["#7a6a2a", "#1e1a0a"], blurb: "Confined to a nursery room, a new mother becomes obsessed with its peeling wallpaper." },
  { id: "the-legend-of-sleepy-hollow", title: "The Legend of Sleepy Hollow", author: "Washington Irving", year: 1820, genres: ["Horror", "Short"], palette: ["#5a4a2a", "#17130b"], blurb: "Schoolmaster Ichabod Crane meets the headless rider of a quiet Hudson Valley village." },
  { id: "the-adventures-of-sherlock-holmes", title: "The Adventures of Sherlock Holmes", author: "Arthur Conan Doyle", year: 1892, genres: ["Mystery"], palette: ["#2f4a5f", "#0b1318"], blurb: "Twelve cases from Baker Street, told by Dr. Watson and solved by the world's greatest detective." },
  { id: "the-hound-of-the-baskervilles", title: "The Hound of the Baskervilles", author: "Arthur Conan Doyle", year: 1902, genres: ["Mystery", "Horror"], palette: ["#3a5a4a", "#0d1713"], blurb: "A family curse, a fogbound moor and the footprint of an enormous hound." },
  { id: "a-study-in-scarlet", title: "A Study in Scarlet", author: "Arthur Conan Doyle", year: 1887, genres: ["Mystery"], palette: ["#6b3a3a", "#1a0d0d"], blurb: "The first meeting of Holmes and Watson, and a murder that points back across the Atlantic." },
  { id: "the-moonstone", title: "The Moonstone", author: "Wilkie Collins", year: 1868, genres: ["Mystery"], palette: ["#3a5f6b", "#0d161a"], blurb: "A cursed Indian diamond vanishes from an English country house on a birthday night." },
  { id: "the-woman-in-white", title: "The Woman in White", author: "Wilkie Collins", year: 1859, genres: ["Mystery"], palette: ["#5a5f6b", "#12141a"], blurb: "A midnight encounter on a London road unravels a conspiracy of identity and inheritance." },
  { id: "the-mysterious-affair-at-styles", title: "The Mysterious Affair at Styles", author: "Agatha Christie", year: 1920, genres: ["Mystery"], palette: ["#4a3a5f", "#120e17"], blurb: "Hercule Poirot's first case: a poisoned heiress and a household full of motives." },
  { id: "the-secret-adversary", title: "The Secret Adversary", author: "Agatha Christie", year: 1922, genres: ["Mystery"], palette: ["#2f5a5a", "#0b1717"], blurb: "Two broke young adventurers stumble onto a missing treaty and a hidden enemy." },
  { id: "crime-and-punishment", title: "Crime and Punishment", author: "Fyodor Dostoevsky", year: 1866, genres: ["Classics"], palette: ["#5f3a3a", "#150d0d"], blurb: "A student murders a pawnbroker to prove a theory and is hunted by his own conscience." },
  { id: "great-expectations", title: "Great Expectations", author: "Charles Dickens", year: 1861, genres: ["Classics"], palette: ["#4a5f3a", "#11180d"], blurb: "An orphan blacksmith's boy is raised up by a mysterious fortune — and learns what it costs." },
  { id: "a-tale-of-two-cities", title: "A Tale of Two Cities", author: "Charles Dickens", year: 1859, genres: ["Classics"], palette: ["#6b2f3a", "#190c10"], blurb: "Love and sacrifice between London and revolutionary Paris." },
  { id: "the-scarlet-letter", title: "The Scarlet Letter", author: "Nathaniel Hawthorne", year: 1850, genres: ["Classics"], palette: ["#7a2a3a", "#1c0a0e"], blurb: "Hester Prynne wears her sin in plain sight in a stern Puritan settlement." },
  { id: "little-women", title: "Little Women", author: "Louisa May Alcott", year: 1868, genres: ["Classics"], palette: ["#8a5a4a", "#22150f"], blurb: "The four March sisters come of age through war, ambition and sisterhood." },
  { id: "the-secret-garden", title: "The Secret Garden", author: "Frances Hodgson Burnett", year: 1911, genres: ["Classics"], palette: ["#3f6b4a", "#0f1a12"], blurb: "A sour orphan discovers a walled garden and brings it — and herself — back to life." },
  { id: "alice-in-wonderland", title: "Alice's Adventures in Wonderland", author: "Lewis Carroll", year: 1865, genres: ["Fantasy", "Classics"], palette: ["#5a3a7a", "#150e1d"], blurb: "Down the rabbit hole after a white rabbit, into a world of riddles and unreasonable queens." },
  { id: "through-the-looking-glass", title: "Through the Looking-Glass", author: "Lewis Carroll", year: 1871, genres: ["Fantasy"], palette: ["#3a4a7a", "#0e1220"], blurb: "Alice steps through a mirror into a land laid out like a giant chessboard." },
  { id: "the-wonderful-wizard-of-oz", title: "The Wonderful Wizard of Oz", author: "L. Frank Baum", year: 1900, genres: ["Fantasy"], palette: ["#2f6b5a", "#0b1a15"], blurb: "A cyclone drops Dorothy in Oz, where a yellow brick road leads to a very ordinary wizard." },
  { id: "peter-pan", title: "Peter Pan", author: "J. M. Barrie", year: 1911, genres: ["Fantasy"], palette: ["#2f5a7a", "#0b161f"], blurb: "The boy who never grew up flies the Darling children to Neverland." },
  { id: "the-wind-in-the-willows", title: "The Wind in the Willows", author: "Kenneth Grahame", year: 1908, genres: ["Fantasy"], palette: ["#4a6b3a", "#121a0e"], blurb: "Mole, Rat, Badger and the reckless Mr. Toad on the riverbank." },
  { id: "leaves-of-grass", title: "Leaves of Grass", author: "Walt Whitman", year: 1855, genres: ["Poetry"], palette: ["#4a6b5a", "#111a15"], blurb: "Whitman's sprawling, democratic song of the self and of America." },
  { id: "poems-of-emily-dickinson", title: "Poems", author: "Emily Dickinson", year: 1890, genres: ["Poetry"], palette: ["#6b5a4a", "#1a1510"], blurb: "Short, slant-rhymed poems from a poet who published almost nothing in her lifetime." },
  { id: "songs-of-innocence-and-experience", title: "Songs of Innocence and of Experience", author: "William Blake", year: 1794, genres: ["Poetry"], palette: ["#7a4a3a", "#1e100c"], blurb: "Blake's paired songs of childhood and its opposite, the two contrary states of the soul." },
  { id: "the-raven-and-other-poems", title: "The Raven and Other Poems", author: "Edgar Allan Poe", year: 1845, genres: ["Poetry", "Horror"], palette: ["#3a3a4a", "#0d0d12"], blurb: "The midnight raven, the lost Lenore, and Poe's darkest verse." },
  { id: "walden", title: "Walden", author: "Henry David Thoreau", year: 1854, genres: ["Non-Fiction"], palette: ["#3f5f3a", "#101a0e"], blurb: "Two years alone in a cabin by a pond, and a case for living deliberately." },
  { id: "narrative-of-the-life-of-frederick-douglass", title: "Narrative of the Life of Frederick Douglass", author: "Frederick Douglass", year: 1845, genres: ["Non-Fiction", "Classics"], palette: ["#5f3f2a", "#170f0a"], blurb: "Douglass's own account of enslavement, resistance and the road to freedom." },
  { id: "the-souls-of-black-folk", title: "The Souls of Black Folk", author: "W. E. B. Du Bois", year: 1903, genres: ["Non-Fiction"], palette: ["#3a4a5f", "#0e1218"], blurb: "Essays on race, double consciousness and the promise of the twentieth century." },
  { id: "the-metamorphosis", title: "The Metamorphosis", author: "Franz Kafka", year: 1915, genres: ["Classics", "Short"], palette: ["#5a5a3a", "#14140e"], blurb: "Gregor Samsa wakes to find himself transformed into a monstrous insect." },
];

export const CLASSIC_BY_ID = Object.fromEntries(CLASSICS.map((w) => [w.id, w]));

export const HOME_ROWS = [
  { id: "trending", label: "Trending Now", picks: ["dracula", "pride-and-prejudice", "the-adventures-of-sherlock-holmes", "frankenstein", "moby-dick", "the-time-machine", "jane-eyre", "the-count-of-monte-cristo", "the-picture-of-dorian-gray", "alice-in-wonderland", "the-hound-of-the-baskervilles", "crime-and-punishment"] },
  { id: "romance", label: "Romance", genres: ["Romance"] },
  { id: "mystery", label: "Mystery & Crime", genres: ["Mystery"] },
  { id: "fantasy-adventure", label: "Fantasy & Adventure", genres: ["Fantasy", "Adventure"] },
  { id: "horror", label: "Horror & Gothic", genres: ["Horror"] },
  { id: "scifi", label: "Science Fiction", genres: ["Science Fiction"] },
  { id: "poetry", label: "Poetry", genres: ["Poetry"] },
  { id: "classics", label: "Classics & Literature", genres: ["Classics"] },
  { id: "nonfiction", label: "Non-Fiction & Memoir", genres: ["Non-Fiction"] },
  { id: "short", label: "Short Reads", genres: ["Short"] },
];

export function buildClassicRows() {
  return HOME_ROWS.map((row) => ({
    id: row.id,
    label: row.label,
    works: row.picks
      ? row.picks.map((id) => CLASSIC_BY_ID[id]).filter(Boolean)
      : CLASSICS.filter((w) => w.genres.some((g) => row.genres.includes(g))),
  })).filter((row) => row.works.length > 0);
}