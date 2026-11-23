import useRootCategories from "../../hooks/categories/useRootCategories";
import useQuizQueryStore from "../../store/quizQueryStore";
import {
  Box,
  Button,
  Card,
  HStack,
  Separator,
  Stack,
  Text,
} from "@chakra-ui/react";
import { LuArrowRight } from "react-icons/lu";
import { useNavigate } from "react-router-dom";
import useSources from "../../hooks/sources/useSources";
import useCreateQuizSession from "../../hooks/quiz-sessions/useCreateQuizSession";
import DifficultyBadge from "../ui/DifficultyBadge";

const QuizSetup = () => {
  const navigate = useNavigate();
  const { data: categories } = useRootCategories();
  const selectedCategoryIds = useQuizQueryStore((s) => s.quizQuery.categoryIds);
  const categoryNames =
    categories
      ?.filter((category) => selectedCategoryIds.includes(category.id))
      .map((category) => category.name)
      .join(", ") || "Any";

  const difficulty = useQuizQueryStore((s) => s.quizQuery.level);
  const { data: sources } = useSources();
  const selectedSourceId = useQuizQueryStore((s) => s.quizQuery.sourceId);
  const source = sources?.find((s) => s.id === selectedSourceId);
  const { mutate, isPending, error } = useCreateQuizSession((session) => {
    navigate(`/sessions/${session.uuid}`);
  });
  const handleStart = () => {
    mutate({
      categoryIds: selectedCategoryIds,
      sourceId: selectedSourceId,
      level: difficulty?.name,
    });
  };

  return (
    <Card.Root maxWidth="xl" variant="elevated">
      <Card.Header>
        <Card.Title>Your quiz</Card.Title>
        <Card.Description>
          Review your selected settings before starting.
        </Card.Description>
      </Card.Header>

      <Card.Body>
        <Stack gap={3}>
          <HStack justify="space-between">
            <Text color="fg.muted">Category</Text>
            <Text fontWeight="medium" textAlign="right">
              {categoryNames}
            </Text>
          </HStack>

          <Separator />

          <HStack justify="space-between">
            <Text color="fg.muted">Difficulty</Text>
            <DifficultyBadge
              gap={2}
              lvl={difficulty?.name ?? null}
              variant="text"
              fontWeight="medium"
            />
          </HStack>

          <Separator />

          <HStack justify="space-between">
            <Text color="fg.muted">Source</Text>
            <Text fontWeight="medium">{source?.name ?? "Any"}</Text>
          </HStack>
        </Stack>
      </Card.Body>
      {error && (
        <Box px={6} pb={2}>
          <Text color="fg.error" textAlign="center" fontSize="sm">
            Failed to create quiz session. Please try again.
          </Text>
        </Box>
      )}
      <Card.Footer justifyContent="center">
        <Button
          gap={2}
          size="lg"
          rounded="full"
          variant="surface"
          loading={isPending}
          disabled={isPending}
          onClick={handleStart}
          _hover={{ background: "blue.600", fontWeight: "bold" }}
        >
          Start quiz
          <LuArrowRight />
        </Button>
      </Card.Footer>
    </Card.Root>
  );
};
export default QuizSetup;
