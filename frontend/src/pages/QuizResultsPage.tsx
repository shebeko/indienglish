import { useParams, Link } from "react-router-dom";
import {
  Badge,
  Box,
  Button,
  Flex,
  Heading,
  HStack,
  Spinner,
  Stack,
  Text,
} from "@chakra-ui/react";

import useQuizSessionResults from "../hooks/quiz-sessions/useQuizSessionResults";
import QuizQuestionCard from "../components/quiz-session/QuizQuestionCard";
import QuizSessionSettingsHeader from "../components/quiz-session/QuizSessionSettingsHeader";
import { useState } from "react";

const QuizResultsPage = () => {
  const { sessionUuid } = useParams();

  const {
    data: results,
    isFetching,
    error,
  } = useQuizSessionResults(sessionUuid!);
  const questions = results?.questions;
  const settings = results?.settings;
  const [showSettings, setShowSettings] = useState(false);

  if (isFetching) {
    return (
      <Flex minHeight="60vh" justify="center" align="center">
        <Spinner size="xl" />
      </Flex>
    );
  }

  if (error || !questions || !settings) {
    return (
      <Flex
        minHeight="60vh"
        direction="column"
        justify="center"
        align="center"
        gap={3}
        padding={5}
        textAlign="center"
      >
        <Heading size="lg">Unable to load quiz results</Heading>
        <Text color="fg.muted" paddingBottom={3}>
          {error
            ? error.message
            : "Something went wrong while loading the results."}
        </Text>
        <Link to="/">Back to home</Link>
      </Flex>
    );
  }

  const total = questions.length;
  const correct = questions.filter((q) => q.isCorrect === true).length;
  const incorrect = questions.filter((q) => q.isCorrect === false).length;
  const unanswered = questions.filter((q) => q.isCorrect === null).length;

  return (
    <Stack gap={8} paddingX={5}>
      <Stack gap={3}>
        <Button
          variant="outline"
          size="sm"
          borderRadius={10}
          onClick={() => setShowSettings((prev) => !prev)}
        >
          {showSettings ? "Hide settings" : "Show settings"}
        </Button>
        {showSettings && <QuizSessionSettingsHeader settings={settings} />}
        <Heading size="2xl">Quiz results</Heading>
        <HStack gap={3} wrap="wrap">
          <Badge colorPalette="green" size="lg">
            Correct: {correct}
          </Badge>

          <Badge colorPalette="red" size="lg">
            Incorrect: {incorrect}
          </Badge>

          <Badge colorPalette="gray" size="lg">
            Unanswered: {unanswered}
          </Badge>

          <Badge size="lg">Total: {total}</Badge>
        </HStack>

        <Text color="fg.muted">
          Review your answers and the correct options below.
        </Text>
      </Stack>

      <Stack gap={6}>
        {questions.map((question, index) => (
          <QuizQuestionCard
            key={question.position}
            question={question}
            selectedOptions={question.selectedOptions}
            mode="review"
            questionNumber={index + 1}
            correctOptions={question.correctOptions}
            metadata={{
              comment: question.comment,
              categories: question.categories,
              topics: question.topics,
            }}
          />
        ))}
      </Stack>

      <Box>
        <Link to="/">Back to home</Link>
      </Box>
    </Stack>
  );
};

export default QuizResultsPage;
