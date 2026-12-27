import { Box, Heading, Text } from "@chakra-ui/react";

const AboutIndienglish = () => {
  return (
    <Box marginTop={3} maxWidth="xl">
      <Heading size="lg" marginBottom={1} textIndent="1.5em">
        About Indienglish
      </Heading>
      <Text
        color={{ base: "gray.800", _dark: "fg.muted" }}
        textAlign="left"
        textIndent="1.5em"
      >
        Practice English with short quizzes on grammar, idioms, phrasal verbs
        and more - no registration required. Choose categories, difficulty and
        source to customize your quiz, or simply click the{" "}
        <Text
          as="span"
          fontWeight="bold"
          color={{ base: "gray.800", _dark: "fg" }}
        >
          Start Quiz
        </Text>{" "}
        button to begin.
      </Text>
      <Text
        color={{ base: "gray.800", _dark: "fg.muted" }}
        textAlign="left"
        marginTop={1}
        textIndent="1.5em"
      >
        Each quiz session includes up to 7 randomly selected questions,
        depending on the availability of questions matching your selected
        criteria.
      </Text>
    </Box>
  );
};

export default AboutIndienglish;
