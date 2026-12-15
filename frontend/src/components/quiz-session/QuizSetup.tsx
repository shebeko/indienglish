import useRootCategories from "../../hooks/categories/useRootCategories";
import useQuizQueryStore from "../../store/quizQueryStore";
import {
  Button,
  Card,
  HStack,
  Separator,
  Stack,
  Text,
  Image,
} from "@chakra-ui/react";
import { LuArrowRight, LuRotateCcw } from "react-icons/lu";
import { useNavigate } from "react-router-dom";
import useSources from "../../hooks/sources/useSources";
import useCreateQuizSession from "../../hooks/quiz-sessions/useCreateQuizSession";
import DifficultyBadge from "../ui/DifficultyBadge";
import { toaster } from "../ui/toaster";
import sourceIcons from "../../data/sourceIcons";
import { ApiError } from "../../services/api-error";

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

  const handleError = (error: Error) => {
    console.error("Failed to create quiz session:", error);
    if (error instanceof ApiError) {
      console.log("API problem details:", error.problem);
    }
    toaster.create({
      title: "Unable to start the quiz",
      description: error.message,
      type: "error",
    });
  };
  const { mutate, isPending } = useCreateQuizSession((session) => {
    navigate(`/sessions/${session.uuid}`);
  }, handleError);

  const handleStart = () => {
    mutate({
      categoryIds: selectedCategoryIds,
      sourceId: selectedSourceId,
      level: difficulty?.name,
    });
  };
  const resetAll = useQuizQueryStore((s) => s.resetAll);
  const isResetDisabled =
    selectedCategoryIds.length === 0 && !difficulty && !selectedSourceId;

  return (
    <Card.Root maxWidth="xl" variant="elevated">
      <Card.Header>
        <HStack justifyContent="space-between">
          <Card.Title>Your Quiz</Card.Title>
          <Button
            size="lg"
            rounded="full"
            variant="subtle"
            onClick={resetAll}
            disabled={isResetDisabled}
            _hover={{
              background: "blue.600",
              color: "gray.200",
            }}
          >
            <LuRotateCcw />
            Reset All
          </Button>
        </HStack>
        <Card.Description>
          Review your selected settings before starting.
        </Card.Description>
      </Card.Header>

      <Card.Body>
        <Stack gap={3}>
          <HStack justify="space-between">
            <Text color="fg.muted">Categories</Text>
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
            <HStack gap={2}>
              <Text fontWeight="medium" textAlign="right">
                {source?.name ?? "Any"}
              </Text>
              {source && sourceIcons[source.name] && (
                <Image
                  src={sourceIcons[source.name]}
                  alt=""
                  boxSize="24px"
                  borderRadius="full"
                  objectFit="cover"
                />
              )}
            </HStack>
          </HStack>
        </Stack>
      </Card.Body>
      <Card.Footer justifyContent="center">
        <Button
          gap={2}
          size="lg"
          rounded="full"
          variant="surface"
          _light={{
            bg: "blue.500",
            color: "gray.200",
            _hover: { bg: "blue.600", color: "gray.300" },
          }}
          _dark={{
            bg: "blue.800",
            color: "gray.200",
            _hover: { bg: "blue.600", color: "gray.200", fontWeight: "bold" },
          }}
          loading={isPending}
          disabled={isPending}
          onClick={handleStart}
        >
          Start Quiz
          <LuArrowRight />
        </Button>
      </Card.Footer>
    </Card.Root>
  );
};
export default QuizSetup;
