import { Button, HStack, Icon } from "@chakra-ui/react";
import { LuFlag } from "react-icons/lu";

interface Props {
  onPrevious: () => void;
  onNext: () => void;
  onFinish: () => void;
  isFirstQuestion: boolean;
  isLastQuestion: boolean;
  isPending: boolean;
}

const QuizNavigation = ({
  onPrevious,
  onNext,
  onFinish,
  isFirstQuestion,
  isLastQuestion,
  isPending,
}: Props) => {
  return (
    <HStack justifyContent="space-between" width="100%">
      <Button
        hidden={isFirstQuestion}
        colorPalette="gray.200"
        variant="outline"
        onClick={onPrevious}
        disabled={isFirstQuestion || isPending}
        _hover={{
          background: { base: "blue.subtle", _dark: "blue.800" },
          borderColor: { base: "blue.600", _dark: "blue.300" },
        }}
      >
        Previous
      </Button>

      {isLastQuestion ? (
        <Button
          marginLeft="auto"
          color="gray.200"
          bgColor={{ base: "blue.500", _dark: "blue.600" }}
          variant="solid"
          onClick={onFinish}
          disabled={isPending}
          _hover={{
            background: { base: "blue.600", _dark: "blue.800" },
          }}
        >
          <Icon as={LuFlag} />
          Finish
        </Button>
      ) : (
        <Button
          colorPalette="gray.200"
          variant="outline"
          marginLeft="auto"
          onClick={onNext}
          disabled={isPending}
          _hover={{
            background: { base: "blue.subtle", _dark: "blue.800" },
            borderColor: { base: "blue.600", _dark: "blue.300" },
          }}
        >
          Next
        </Button>
      )}
    </HStack>
  );
};

export default QuizNavigation;
