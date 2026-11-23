INSERT INTO sources
VALUES (1, 'BBC Learning English', 'www.bbclearningenglish.com'),
       (2, 'Cambridge', 'www.cambridge.org/english'),
       (3, 'British Council', null),
       (4, 'BBC Learning English Tigrinya group', null),
       (5, 'EnglishGrammar', 'https://www.englishgrammar.org/'),
       (6, 'ABC Australia LearnEnglish', null),
       (7, 'Woodward English', 'http://www.woodwardenglish.com/'),
       (8, 'Cambridge Dictionary+Plus', 'https://dictionary.cambridge.org/plus/');

SELECT setval(
               pg_get_serial_sequence('sources', 'source_id'),
               (SELECT MAX(source_id) FROM sources),
               true
       );
