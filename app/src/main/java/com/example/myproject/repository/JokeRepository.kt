package com.example.myproject.repository

import com.example.myproject.model.Joke
import kotlin.random.Random

class JokeRepository {
    private val jokes = listOf(
        Joke("Why don't scientists trust atoms?", "Because they make up everything!"),
        Joke("What did one ocean say to the other ocean?", "Nothing, they just waved!"),
        Joke("Why did the scarecrow win an award?", "Because he was outstanding in his field!"),
        Joke("What do you call a fake noodle?", "An impasta!"),
        Joke("How does a penguin build its house?", "Igloos it together!"),
        Joke("Why don't skeletons fight each other?", "They don't have the guts."),
        Joke("What do you call a bear with no teeth?", "A gummy bear!"),
        Joke("Why did the math book look sad?", "Because it had too many problems."),
        Joke("What's orange and sounds like a parrot?", "A carrot!"),
        Joke("Why couldn't the bicycle stand up by itself?", "It was two tired!"),
        Joke("What do you call a factory that makes good products?", "A satisfactory!"),
        Joke("Why did the tomato turn red?", "Because it saw the salad dressing!"),
        Joke("What did the grape do when he got stepped on?", "He let out a little wine!"),
        Joke("Why did the cookie go to the hospital?", "Because it felt crummy!"),
        Joke("What do you call a sleeping bull?", "A bulldozer!"),
        Joke("Why don't eggs tell jokes?", "They'd crack each other up!"),
        Joke("What do you call a belt made of watches?", "A waist of time!"),
        Joke("Why did the golfer bring two pairs of pants?", "In case he got a hole in one!"),
        Joke("What do you call a fish wearing a bowtie?", "Sofishticated!"),
        Joke("Why did the picture go to jail?", "Because it was framed!"),
        Joke("What do you get when you cross a snowman and a vampire?", "Frostbite!"),
        Joke("Why did the banker leave his job?", "He lost interest!"),
        Joke("What do you call a dog that does magic tricks?", "A labracadabrador!"),
        Joke("Why don't some couples go to the gym?", "Because some relationships don't work out!"),
        Joke("What do you call a cow with no legs?", "Ground beef!"),
        Joke("Why did the coffee file a police report?", "It got mugged!"),
        Joke("What do you call a pile of cats?", "A meowntain!"),
        Joke("Why did the man put his money in the freezer?", "He wanted cold hard cash!"),
        Joke("What do you call a fly without wings?", "A walk!"),
        Joke("Why did the student eat his homework?", "Because the teacher said it was a piece of cake!"),
        Joke("What do you call a bear in the rain?", "A drizzly bear!"),
        Joke("Why did the stadium get hot after the game?", "All of the fans left!"),
        Joke("What do you call a dinosaur with an extensive vocabulary?", "A thesaurus!"),
        Joke("Why did the can crusher quit his job?", "Because it was soda pressing!"),
        Joke("What do you call a sheep with no legs?", "A cloud!"),
        Joke("Why did the musician get locked out of his house?", "He forgot his keys and couldn't find his piano!"),
        Joke("What do you call a deer with no eyes?", "No eye deer!"),
        Joke("Why did the calendar break up with the clock?", "They had different dates!"),
        Joke("What do you call a cow playing a musical instrument?", "A moo-sician!"),
        Joke("Why did the tree go to the dentist?", "It needed a root canal!"),
        Joke("What do you call a chicken crossing the playground?", "A fowl ball!"),
        Joke("Why did the computer go to the doctor?", "It had a virus!"),
        Joke("What do you call a cat that loves to bowl?", "A cat-erpillar!"),
        Joke("Why did the hipster burn his tongue?", "He drank his coffee before it was cool!"),
        Joke("What do you call a lazy kangaroo?", "A pouch potato!"),
        Joke("Why did the banana go to the doctor?", "Because it wasn't peeling well!"),
        Joke("What do you call an alligator in a vest?", "An investigator!"),
        Joke("Why did the octopus cross the road?", "To get to the other tide!")
    )

    fun getRandomJoke(): Joke {
        return jokes[Random.nextInt(jokes.size)]
    }
}