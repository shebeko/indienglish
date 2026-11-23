INSERT INTO categories (category_id, name, grammar_point)
VALUES (1, 'Grammar', NULL),
       (2, 'Vocabulary', NULL),
       (3, 'Collocations', NULL),
       (4, 'Reading', NULL),
       (5, 'Phrasal verbs', NULL),
       (6, 'Idioms', NULL),
       (7, 'IELTS', NULL),
       (8, 'Slang', NULL);

-- (1) Present and past
INSERT INTO categories (category_id, name, grammar_point)
VALUES (9, 'Present and past', NULL),
       (10, 'Present Continuous (I am doing)', 1),
       (11, 'Present Simple (I do)', 2),
       (12, 'Present continuous and present simple 1 (I am doing and I do)', 3),
       (13, 'Present continuous and present simple 2 (I am doing and I do)', 4),
       (14, 'Past simple (I did)', 5),
       (15, 'Past continuous (I was doing)', 6);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 9),
       (9, 10),
       (9, 11),
       (9, 12),
       (9, 13),
       (9, 14),
       (9, 15);

-- (2) Present perfect and past
INSERT INTO categories (category_id, name, grammar_point)
VALUES (16, 'Present perfect and past', NULL),
       (17, 'Present perfect 1 (I have done)', 7),
       (18, 'Present perfect 2 (I have done)', 8),
       (19, 'Present perfect continuous (I have been doing)', 9),
       (20, 'Present perfect continuous and simple (I have been doing and I have done)', 10),
       (21, 'how long have you (been) … ?', 11),
       (22, 'for and since when … ? and how long … ?', 12),
       (23, 'Present perfect and past 1 (I have done and I did)', 13),
       (24, 'Present perfect and past 2 (I have done and I did)', 14),
       (25, 'Past perfect (I had done)', 15),
       (26, 'Past perfect continuous (I had been doing)', 16),
       (27, 'have and have got', 17),
       (28, 'used to (do)', 18);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 16),
       (16, 17),
       (16, 18),
       (16, 19),
       (16, 20),
       (16, 21),
       (16, 22),
       (16, 23),
       (16, 24),
       (16, 25),
       (16, 26),
       (16, 27),
       (16, 28);

-- (3) Future
INSERT INTO categories (category_id, name, grammar_point)
VALUES (29, 'Future', NULL),
       (30, 'Present tenses (I am doing / I do) for the future', 19),
       (31, 'I’m going to (do)', 20),
       (32, 'will and shall 1', 21),
       (33, 'will and shall 2', 22),
       (34, 'I will and I’m going to', 23),
       (35, 'will be doing and will have done', 24),
       (36, 'when I do and when I’ve done if and when', 25);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 29),
       (29, 30),
       (29, 31),
       (29, 32),
       (29, 33),
       (29, 34),
       (29, 35),
       (29, 36);

-- (4) Modals
INSERT INTO categories (category_id, name, grammar_point)
VALUES (37, 'Modals', NULL),
       (38, 'can, could and (be) able to', 26),
       (39, 'could (do) and could have (done)', 27),
       (40, 'must and can’t', 28),
       (41, 'may and might 1', 29),
       (42, 'may and might 2', 30),
       (43, 'have to and must', 31),
       (44, 'must mustn’t needn’t', 32),
       (45, 'should 1', 33),
       (46, 'should 2', 34),
       (47, 'I’d better … it’s time …', 35),
       (48, 'would', 36),
       (49, 'can/could/would you … ? etc. (Requests, offers, permission and invitations)', 37);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 37),
       (37, 38),
       (37, 39),
       (37, 40),
       (37, 41),
       (37, 42),
       (37, 43),
       (37, 44),
       (37, 45),
       (37, 46),
       (37, 47),
       (37, 48),
       (37, 49);

-- (5) if and wish
INSERT INTO categories (category_id, name, grammar_point)
VALUES (50, 'if and wish', NULL),
       (51, 'if I do … and if I did …', 38),
       (52, 'if I knew … I wish I knew …', 39),
       (53, 'if I had known … I wish I had known …', 40),
       (54, 'wish', 41);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 50),
       (50, 51),
       (50, 52),
       (50, 53),
       (50, 54);

-- (6) Passive
INSERT INTO categories (category_id, name, grammar_point)
VALUES (55, 'Passive', NULL),
       (56, 'Passive 1 (is done / was done)', 42),
       (57, 'Passive 2 (be done / been done / being done)', 43),
       (58, 'Passive 3', 44),
       (59, 'it is said that … he is said to … he is supposed to …', 45),
       (60, 'have something done', 46);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 55),
       (55, 56),
       (55, 57),
       (55, 58),
       (55, 59),
       (55, 60);

-- (7) Reported speech
INSERT INTO categories (category_id, name, grammar_point)
VALUES (61, 'Reported speech', NULL),
       (62, 'Reported speech 1 (he said that …)', 47),
       (63, 'Reported speech 2', 48);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 61),
       (61, 62),
       (61, 63);

-- (8) Questions and auxiliary verbs
INSERT INTO categories (category_id, name, grammar_point)
VALUES (64, 'Questions and auxiliary verbs', NULL),
       (65, 'Questions 1', 49),
       (66, 'Questions 2 (do you know where … ? / he asked me where …)', 50),
       (67, 'Auxiliary verbs (have/do/can etc.)', 51),
       (68, 'Question tags (do you? isn’t it? etc.)', 52);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 64),
       (64, 65),
       (64, 66),
       (64, 67),
       (64, 68);

-- (9) -ing and to ...
INSERT INTO categories (category_id, name, grammar_point)
VALUES (69, '-ing and to …', NULL),
       (70, 'Verb + -ing (enjoy doing / stop doing etc.)', 53),
       (71, 'Verb + to … (decide to … / forget to … etc.)', 54),
       (72, 'Verb (+ object) + to … (I want you to …)', 55),
       (73, 'Verb + -ing or to … 1 (remember, regret etc.)', 56),
       (74, 'Verb + -ing or to … 2 (try, need, help)', 57),
       (75, 'Verb + -ing or to … 3 (like / would like etc.)', 58),
       (76, 'prefer and would rather', 59),
       (77, 'Preposition (in/for/about etc.) + -ing', 60),
       (78, 'be/get used to … (I’m used to …)', 61),
       (79, 'Verb + preposition + -ing (succeed in -ing / insist on -ing etc.)', 62),
       (80, 'there’s no point in -ing, it’s worth -ing etc.', 63),
       (81, 'to … , for … and so that …', 64),
       (82, 'Adjective + to …', 65),
       (83, 'to … (afraid to do) and preposition + -ing (afraid of -ing)', 66),
       (84, 'see somebody do and see somebody doing', 67),
       (85, '-ing clauses (He hurt his knee playing football.)', 68);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 69),
       (69, 70),
       (69, 71),
       (69, 72),
       (69, 73),
       (69, 74),
       (69, 75),
       (69, 76),
       (69, 77),
       (69, 78),
       (69, 79),
       (69, 80),
       (69, 81),
       (69, 82),
       (69, 83),
       (69, 84),
       (69, 85);

-- (10) Articles and nouns
INSERT INTO categories (category_id, name, grammar_point)
VALUES (86, 'Articles and nouns', NULL),
       (87, 'Countable and uncountable 1', 69),
       (88, 'Countable and uncountable 2', 70),
       (89, 'Countable nouns with a/an and some', 71),
       (90, 'a/an and the', 72),
       (91, 'the 1', 73),
       (92, 'the 2 (school / the school etc.)', 74),
       (93, 'the 3 (children / the children)', 75),
       (94, 'the 4 (the giraffe / the telephone / the old etc.)', 76),
       (95, 'Names with and without the 1', 77),
       (96, 'Names with and without the 2', 78),
       (97, 'Singular and plural', 79),
       (98, 'Noun + noun (a bus driver / a headache)', 80),
       (99, '-''s (your sister''s name) and of...(the name of the book)', 81);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 86),
       (86, 87),
       (86, 88),
       (86, 89),
       (86, 90),
       (86, 91),
       (86, 92),
       (86, 93),
       (86, 94),
       (86, 95),
       (86, 96),
       (86, 97),
       (86, 98),
       (86, 99);

-- (11) Pronouns and determiners
INSERT INTO categories (category_id, name, grammar_point)
VALUES (100, 'Pronouns and determiners', NULL),
       (101, 'myself/yourself/themselves etc.', 82),
       (102, 'a friend of mine / my own house / on my own / by myself', 83),
       (103, 'there … and it …', 84),
       (104, 'some and any', 85),
       (105, 'no/none/any nothing/nobody etc.', 86),
       (106, 'much, many, little, few, a lot, plenty', 87),
       (107, 'all / all of most / most of no / none of etc.', 88),
       (108, 'both / both of neither / neither of either / either of', 89),
       (109, 'all / every / whole', 90),
       (110, 'each and every', 91);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 100),
       (100, 101),
       (100, 102),
       (100, 103),
       (100, 104),
       (100, 105),
       (100, 106),
       (100, 107),
       (100, 108),
       (100, 109),
       (100, 110);

-- (12) Relative clauses
INSERT INTO categories (category_id, name, grammar_point)
VALUES (111, 'Relative clauses', NULL),
       (112, 'Relative clauses 1: clauses with who/that/which', 92),
       (113, 'Relative clauses 2: clauses with and without who/that/which', 93),
       (114, 'Relative clauses 3: whose/whom/where', 94),
       (115, 'Relative clauses 4: extra information clauses (1)', 95),
       (116, 'Relative clauses 5: extra information clauses (2)', 96),
       (117, '-ing and -ed clauses (the woman talking to Tom, the boy injured in the accident)', 97);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 111),
       (111, 112),
       (111, 113),
       (111, 114),
       (111, 115),
       (111, 116),
       (111, 117);

-- (13) Adjectives and adverbs
INSERT INTO categories (category_id, name, grammar_point)
VALUES (118, 'Adjectives and adverbs', NULL),
       (119, 'Adjectives ending in -ing and -ed (boring/bored etc.)', 98),
       (120, 'Adjectives: a nice new house, you look tired', 99),
       (121, 'Adjectives and adverbs 1 (quick/quickly)', 100),
       (122, 'Adjectives and adverbs 2 (well, fast, late, hard/hardly)', 101),
       (123, 'so and such', 102),
       (124, 'enough and too', 103),
       (125, 'quite, pretty, rather and fairly', 104),
       (126, 'Comparative 1 (cheaper, more expensive etc.)', 105),
       (127, 'Comparative 2 (much better / any better etc.)', 106),
       (128, 'Comparative 3 (as ... as / than)', 107),
       (129, 'Superlative (the longest, the most enjoyable etc.)', 108),
       (130, 'Word order 1: verb + object; place and time', 109),
       (131, 'Word order 2: adverbs with the verb', 110),
       (132, 'still  any more  yet  already', 111),
       (133, 'even', 112);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 118),
       (118, 119),
       (118, 120),
       (118, 121),
       (118, 122),
       (118, 123),
       (118, 124),
       (118, 125),
       (118, 126),
       (118, 127),
       (118, 128),
       (118, 129),
       (118, 130),
       (118, 131),
       (118, 132),
       (118, 133);

-- (14) Conjunctions and prepositions
INSERT INTO categories (category_id, name, grammar_point)
VALUES (134, 'Conjunctions and prepositions', NULL),
       (135, 'although  though  even though  in spite of  despite', 113),
       (136, 'in case', 114),
       (137, 'unless  as long as  provided', 115),
       (138, 'as (as I walked .../ as I was ... etc.)', 116),
       (139, 'like and as', 117),
       (140, 'like  as if', 118),
       (141, 'during  for  while', 119),
       (142, 'by and until  by the time...', 120);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 134),
       (134, 135),
       (134, 136),
       (134, 137),
       (134, 138),
       (134, 139),
       (134, 140),
       (134, 141),
       (134, 142);

-- (15) Prepositions
INSERT INTO categories (category_id, name, grammar_point)
VALUES (143, 'Prepositions', NULL),
       (144, 'at/on/in (time)', 121),
       (145, 'on time and in time   at the end and in the end', 122),
       (146, 'in/at/on (position) 1', 123),
       (147, 'in/at/on (position) 2', 124),
       (148, 'in/at/on (position) 3', 125),
       (149, 'to, at, in and into', 126),
       (150, 'in/on/at (other uses)', 127),
       (151, 'by', 128),
       (152, 'Noun + preposition (reason for, cause of etc.)', 129),
       (153, 'Adjective + preposition 1', 130),
       (154, 'Adjective + preposition 2', 131),
       (155, 'Verb + preposition 1   to and at', 132),
       (156, 'Verb + preposition 2   about/for/of/after', 133),
       (157, 'Verb + preposition 3   about and of', 134),
       (158, 'Verb + preposition 4   of/for/from/on', 135),
       (159, 'Verb + preposition 5   in/into/with/to/on', 136);

INSERT INTO subcategories (adding_category_id, added_category_id)
VALUES (1, 143),
       (143, 144),
       (143, 145),
       (143, 146),
       (143, 147),
       (143, 148),
       (143, 149),
       (143, 150),
       (143, 151),
       (143, 152),
       (143, 153),
       (143, 154),
       (143, 155),
       (143, 156),
       (143, 157),
       (143, 158),
       (143, 159);

SELECT setval(
               pg_get_serial_sequence('categories', 'category_id'),
               (SELECT MAX(category_id) FROM categories),
               true
       );