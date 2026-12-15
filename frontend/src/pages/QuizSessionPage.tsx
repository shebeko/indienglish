import { useEffect, useState } from "react";
import useQuizSession from "../hooks/quiz-sessions/useQuizSession";
import { Link, useNavigate, useParams } from "react-router-dom";
import useQuizSessionQuestion from "../hooks/quiz-sessions/useQuizSessionQuestion";
import {
  Box,
  Button,
  Container,
  Dialog,
  Flex,
  Heading,
  Spinner,
  Text,
} from "@chakra-ui/react";
import QuizProgress from "../components/ui/QuizProgress";
import QuizQuestionCard from "../components/quiz-session/QuizQuestionCard";
import QuizNavigation from "../components/quiz-session/QuizNavigation";
import useSaveQuizAnswer from "../hooks/quiz-sessions/useSaveQuizAnswer";
import { toaster } from "../components/ui/toaster";
import useUnansweredQuestions from "../hooks/quiz-sessions/useUnansweredQuestions";
import useCompleteQuizSession from "../hooks/quiz-sessions/useCompleteQuizSession";

const QuizSessionPage = () => {
  const { sessionUuid } = useParams();
  const navigate = useNavigate();

  const [position, setPosition] = useState(1);
  const [unansweredPositions, setUnansweredPositions] = useState<number[]>([]);
  const [isFinishDialogOpen, setIsFinishDialogOpen] = useState(false);

  const {
    data: session,
    isLoading: isSessionLoading,
    error: sessionError,
  } = useQuizSession(sessionUuid!);

  const {
    data: question,
    isLoading: isQuestionLoading,
    error: questionError,
  } = useQuizSessionQuestion({
    sessionUuid: sessionUuid!,
    position,
    enabled: session?.status === "IN_PROGRESS",
  });

  const { refetch } = useUnansweredQuestions(sessionUuid!);

  const completeSessionMutation = useCompleteQuizSession(sessionUuid!);

  const [answerDraft, setAnswerDraft] = useState<{
    sessionUuid: string;
    position: number;
    options: string[];
  } | null>(null);

  const selectedOptions =
    answerDraft?.sessionUuid === sessionUuid &&
    answerDraft?.position === position
      ? answerDraft.options
      : question?.position === position
        ? (question.selectedOptions ?? [])
        : [];

  const handleOptionsChange = (options: string[]) => {
    setAnswerDraft({
      sessionUuid: sessionUuid!,
      position,
      options,
    });
  };

  useEffect(() => {
    if (session?.status === "COMPLETED") {
      navigate(`/sessions/${sessionUuid}/results`, { replace: true });
    }
  }, [session, sessionUuid, navigate]);

  const saveAnswerMutation = useSaveQuizAnswer(
    sessionUuid!,
    position,
    selectedOptions,
  );

  const saveAnswerIfChanged = async (): Promise<boolean> => {
    if (!question || question.position !== position) {
      return false;
    }

    const savedOptions = question.selectedOptions ?? [];
    const hasChanged =
      savedOptions.length !== selectedOptions.length ||
      !savedOptions.every((option) => selectedOptions.includes(option));

    if (hasChanged) {
      await saveAnswerMutation.mutateAsync();
    }
    return true;
  };

  const navigateQuestion = async (targetPosition: number): Promise<boolean> => {
    if (saveAnswerMutation.isPending) return false;
    try {
      const saved = await saveAnswerIfChanged();

      if (!saved) return false;

      setPosition(targetPosition);
      return true;
    } catch (error) {
      console.error("Failed to save answer:", error);

      toaster.create({
        title: "Failed to save your answer",
        description: "Please try again. You haven't left this question.",
        type: "error",
        duration: 5000,
      });
      return false;
    }
  };

  const goToPrevious = async () => {
    navigateQuestion(position - 1);
  };

  const goToNext = async () => {
    navigateQuestion(position + 1);
  };

  const handleError = (error: unknown) => {
    console.error("Failed to finish quiz:", error);

    toaster.create({
      title: "Unable to finish the quiz",
      description: "Please try again.",
      type: "error",
      duration: 5000,
    });
  };

  const completeQuiz = async () => {
    await completeSessionMutation.mutateAsync({
      position,
      selectedOptions,
    });

    navigate(`/sessions/${sessionUuid}/results`, { replace: true });
  };

  const handleFinish = async () => {
    try {
      const { data, error } = await refetch();

      if (error || !data) {
        throw error ?? new Error("Unable to check unanswered questions");
      }
      const unanswered = new Set(data.unansweredPositions);
      // check the answer to the current question
      if (selectedOptions.length > 0) {
        unanswered.delete(position);
      } else {
        unanswered.add(position);
      }
      const positions = [...unanswered].sort((a, b) => a - b);
      if (positions.length > 0) {
        setUnansweredPositions(positions);
        setIsFinishDialogOpen(true);
        return;
      }
      await completeQuiz();
    } catch (error) {
      handleError(error);
    }
  };

  const handleReviewUnanswered = async () => {
    const firstUnanswered = unansweredPositions[0];

    const navigated = await navigateQuestion(firstUnanswered);
    if (navigated) {
      setIsFinishDialogOpen(false);
    }
  };

  const handleFinishAnyway = async () => {
    try {
      await completeQuiz();
    } catch (error) {
      handleError(error);
    }
  };

  if (sessionError) {
    return (
      <Flex
        minHeight="60vh"
        direction="column"
        justify="center"
        align="center"
        padding={5}
        textAlign="center"
      >
        <Heading size="lg">Unable to load quiz session</Heading>
        <Text color="fg.muted" paddingBottom={3}>
          {sessionError.message}
        </Text>
        <Link to="/">Back to home</Link>
      </Flex>
    );
  }

  if (questionError) {
    return (
      <Flex
        minHeight="60vh"
        direction="column"
        justify="center"
        align="center"
        padding={5}
        textAlign="center"
      >
        <Heading size="lg">Unable to load quiz question</Heading>
        <Text color="fg.muted">{questionError.message}</Text>
      </Flex>
    );
  }

  if (
    isSessionLoading ||
    !session ||
    session.status === "COMPLETED" ||
    isQuestionLoading ||
    question?.position !== position
  ) {
    return (
      <Flex minHeight="60vh" justify="center" align="center">
        <Spinner size="xl" />
      </Flex>
    );
  }

  if (!question) return null;

  return (
    <>
      <Container>
        <QuizProgress
          position={position}
          totalQuestions={session.questionCount}
        />
        <Box paddingTop={2} paddingBottom={2}>
          <QuizNavigation
            onPrevious={goToPrevious}
            onNext={goToNext}
            onFinish={handleFinish}
            isFirstQuestion={position === 1}
            isLastQuestion={position === session.questionCount}
            isPending={saveAnswerMutation.isPending}
          />
        </Box>
        {session && (
          <Box className={"quiz-card"}>
            <QuizQuestionCard
              key={question.position}
              question={question}
              selectedOptions={selectedOptions}
              onOptionsChange={handleOptionsChange}
              mode="interactive"
            />
          </Box>
        )}
      </Container>
      <Dialog.Root
        open={isFinishDialogOpen}
        onOpenChange={(e) => setIsFinishDialogOpen(e.open)}
      >
        <Dialog.Backdrop />
        <Dialog.Positioner>
          <Dialog.Content>
            <Dialog.Header>
              <Dialog.Title>Unanswered questions</Dialog.Title>
            </Dialog.Header>

            <Dialog.Body>
              <Text>You haven't answered the following questions:</Text>

              <Text marginTop={2} fontWeight="medium">
                {unansweredPositions.join(", ")}
              </Text>

              <Text marginTop={3}>
                You can review them before finishing or complete the quiz
                without answering them.
              </Text>
            </Dialog.Body>

            <Dialog.Footer>
              <Button
                variant="outline"
                disabled={completeSessionMutation.isPending}
                onClick={handleReviewUnanswered}
              >
                Review unanswered
              </Button>

              <Button
                colorPalette="blue"
                disabled={completeSessionMutation.isPending}
                onClick={handleFinishAnyway}
              >
                Finish anyway
              </Button>
            </Dialog.Footer>
          </Dialog.Content>
        </Dialog.Positioner>
      </Dialog.Root>
    </>
  );
};

export default QuizSessionPage;
