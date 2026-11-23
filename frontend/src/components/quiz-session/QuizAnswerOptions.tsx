import type { OptionsMap } from "../../entities/OptionsMap";
import { Checkbox, RadioGroup, Stack } from "@chakra-ui/react";

type QuizAnswerOptionsProps = {
  options: OptionsMap;
  multipleChoice: boolean;
  selectedOptions: string[];
} & (
  | {
      mode: "interactive";
      onChange: (options: string[]) => void;
    }
  | {
      mode: "review";
      correctOptions: string[];
      onChange?: never;
    }
);

const QuizAnswerOptions = (props: QuizAnswerOptionsProps) => {
  const { options, multipleChoice, selectedOptions, mode } = props;
  const correctOptions = mode === "review" ? props.correctOptions : [];

  const handleChange = (newOptions: string[]) => {
    if (mode === "interactive") {
      props.onChange(newOptions);
    }
  };

  const getOptionStyles = (key: string) => {
    if (mode === "interactive") {
      return {
        _hover: { bg: "bg.muted" },
        _checked: {
          bg: "blue.subtle",
          borderColor: "blue.solid",
        },
      };
    }

    const isCorrect = correctOptions.includes(key);
    const isSelected = selectedOptions.includes(key);

    if (isCorrect) {
      return {
        bg: "green.subtle",
        borderColor: "green.solid",
      };
    }

    if (isSelected) {
      return {
        bg: "red.subtle",
        borderColor: "red.solid",
      };
    }

    return {};
  };

  if (!multipleChoice) {
    return (
      <RadioGroup.Root
        value={selectedOptions[0] ?? ""}
        onValueChange={(details) =>
          handleChange(details.value ? [details.value] : [])
        }
        disabled={mode === "review"}
      >
        <Stack gap={3}>
          {Object.entries(options).map(([key, value]) => (
            <RadioGroup.Item
              key={key}
              value={key}
              padding={3}
              borderRadius="md"
              borderWidth="1px"
              borderColor="border"
              {...getOptionStyles(key)}
            >
              <RadioGroup.ItemHiddenInput />
              <RadioGroup.ItemIndicator />
              <RadioGroup.ItemText
                fontSize={{ base: "md", md: "lg" }}
                lineHeight="1.3"
              >
                {key.toLowerCase()}) {value}
              </RadioGroup.ItemText>
            </RadioGroup.Item>
          ))}
        </Stack>
      </RadioGroup.Root>
    );
  }

  return (
    <Stack gap={3}>
      {Object.entries(options).map(([key, value]) => {
        return (
          <Checkbox.Root
            key={key}
            padding={3}
            borderRadius="md"
            borderWidth="1px"
            borderColor="border"
            checked={selectedOptions.includes(key)}
            disabled={mode === "review"}
            onCheckedChange={(details) => {
              if (mode !== "interactive") return;

              handleChange(
                details.checked
                  ? [...selectedOptions, key]
                  : selectedOptions.filter((item) => item !== key),
              );
            }}
            {...getOptionStyles(key)}
          >
            <Checkbox.HiddenInput />
            <Checkbox.Control />
            <Checkbox.Label
              fontSize={{ base: "md", md: "lg" }}
              lineHeight="1.5"
            >
              {key.toLowerCase()}) {value}
            </Checkbox.Label>
          </Checkbox.Root>
        );
      })}
    </Stack>
  );
};

export default QuizAnswerOptions;
