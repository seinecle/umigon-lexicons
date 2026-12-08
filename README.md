# Umigon-lexicons
Includes lexicons with Boolean conditions and conditional expressions, and procedures to evaluate those. These are the fundamental blocks underpinning applications in sentiment analysis, emotion identification and more.

## Where are the lexicons?

Edit word lists in [umigon-static-files](https://github.com/seinecle/umigon-static-files). This library loads those files and evaluates their conditions. Use the resource layout and configuration documented there. Pass a nonblank language code to the loader. Its `load()` method reports a blank or absent language code with `IllegalArgumentException`.

## Try it

These lexicons are implemented in a click-and-point, free, registration-free [web application](https://nocodefunctions.com).

## Multilingual

* The resource tree contains English, French and Spanish lexicons and shared multilingual rules.

## License

[MIT License](LICENSE.md).

## Credit
* Author: [Clément Levallois](https://twitter.com/seinecle)
* Contributor for the lexicons in Spanish: [Emma Léger](https://www.linkedin.com/in/emmaleger/)

For academic use, cite this reference:

Levallois, Clement. “[Umigon: Sentiment analysis on Tweets based on terms lists and heuristics](https://aclanthology.org/S13-2068/)”. Proceedings of the 7th International Workshop on Semantic Evaluation (SemEval), 2013, Atlanta, Georgia

## Contact
Clement Levallois, @seinecle on Twitter or [https://clementlevallois.net](https://clementlevallois.net)
