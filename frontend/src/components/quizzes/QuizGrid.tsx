import { SimpleGrid, Text } from "@chakra-ui/react";
import useQuizzes from "../../hooks/quizzes/useQuizzes";
import QuizCardContainer from "./QuizCardContainer";
import QuizCardSkeleton from "./QuizCardSkeleton";
import QuizCard from "./QuizCard";

const QuizGrid = () => {
  const { data: quizzes, isPending, error } = useQuizzes();
  const skeletons = [1, 2, 3, 4, 5, 6];

  if (error) return <Text paddingX={5}>{error.message}</Text>;

  return (
    <SimpleGrid columns={{ base: 1, md: 2, lg: 3, xl: 4 }} gap={6} paddingX={5}>
      {isPending &&
        skeletons.map((skeleton) => (
          <QuizCardContainer key={skeleton}>
            <QuizCardSkeleton />
          </QuizCardContainer>
        ))}
      {quizzes?.map((quiz) => (
        <QuizCardContainer key={quiz.id}>
          <QuizCard quiz={quiz} />
        </QuizCardContainer>
      ))}
    </SimpleGrid>
  );
};

export default QuizGrid;
