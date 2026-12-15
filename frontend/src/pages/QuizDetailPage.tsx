import { useParams } from "react-router-dom";
import { Box, Flex, Heading, Image, Spinner, Text } from "@chakra-ui/react";
import useQuiz from "../hooks/quizzes/useQuiz";
import useCategories from "../hooks/categories/useCategories";
import useTopics from "../hooks/topics/useTopics";
import useSources from "../hooks/sources/useSources";
import QuizEditForm from "../components/form/QuizEditForm";
import useUpdateQuiz from "../hooks/quizzes/useUpdateQuiz";

const QuizDetailPage = () => {
  const { id } = useParams();
  const quizId = Number(id);

  const quizQuery = useQuiz(quizId);
  const categoriesQuery = useCategories();
  const topicsQuery = useTopics();
  const sourcesQuery = useSources();
  const updateQuiz = useUpdateQuiz(quizId);

  if (!id || !Number.isInteger(quizId) || quizId <= 0) {
    return (
      <Text textAlign="center" paddingX={5}>
        Invalid quiz ID {id}
      </Text>
    );
  }

  if (
    quizQuery.isPending ||
    categoriesQuery.isPending ||
    topicsQuery.isPending ||
    sourcesQuery.isPending
  ) {
    return (
      <Flex justify="center" align="center" minHeight="200px">
        <Spinner />
      </Flex>
    );
  }

  const error =
    quizQuery.error ??
    categoriesQuery.error ??
    topicsQuery.error ??
    sourcesQuery.error;

  if (error) {
    return (
      <Text textAlign="center" paddingX={5}>
        {error.message}
      </Text>
    );
  }

  if (
    !quizQuery.data ||
    !categoriesQuery.data ||
    !topicsQuery.data ||
    !sourcesQuery.data
  ) {
    return (
      <Text textAlign="center" paddingX={5}>
        Quiz data is unavailable.
      </Text>
    );
  }

  const quiz = quizQuery.data;

  return (
    <Box maxW="1200px" marginX="auto" padding={5}>
      <Heading
        marginBottom={5}
        fontSize="2xl"
        background="blue.600"
        borderRadius={10}
      >
        Quiz #{quiz.id}
      </Heading>

      <Image
        src={quiz.pictureUrl}
        alt={`Quiz ${quiz.id}`}
        width="100%"
        maxHeight="400px"
        objectFit="contain"
        marginBottom={6}
      />

      <QuizEditForm
        quiz={quiz}
        categories={categoriesQuery.data}
        topics={topicsQuery.data}
        sources={sourcesQuery.data}
        onSubmit={(request) => {
          updateQuiz.mutate(request);
        }}
      />
    </Box>
  );
};

export default QuizDetailPage;
