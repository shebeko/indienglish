import { useEffect } from "react";
import { useFieldArray, useForm, useWatch } from "react-hook-form";
import {
  Box,
  Button,
  Field,
  Fieldset,
  Grid,
  Heading,
  Stack,
  Text,
  Textarea,
} from "@chakra-ui/react";

import type QuizEdit from "../../entities/QuizEdit";
import type Category from "../../entities/Category";
import type Topic from "../../entities/Topic";
import type Source from "../../entities/Source";
import type { Status } from "../../entities/Status";
import React from "react";
import type { QuizUpdateRequest } from "../../dto/quiz/QuizUpdateRequest";

interface FormValues {
  categorySelections: { id: string }[];
  topicSelections: { id: string }[];
  sourceId: string;
  status: Status;
  comment: string;
}

interface Props {
  quiz: QuizEdit;
  categories: Category[];
  topics: Topic[];
  sources: Source[];
  onSubmit: (request: QuizUpdateRequest) => void;
}

const statuses: Status[] = [
  "UPLOADED",
  "ON_EDIT",
  "CONFIRMED",
  "SUSPENDED",
  "REJECTED",
];

const QuizEditForm = ({
  quiz,
  categories,
  topics,
  sources,
  onSubmit,
}: Props) => {
  const { register, control, handleSubmit, reset } = useForm<FormValues>({
    defaultValues: {
      categorySelections: [{ id: "" }],
      topicSelections: [{ id: "" }],
      sourceId: "",
      status: quiz.status,
      comment: quiz.comment ?? "",
    },
  });

  const {
    fields: categoryFields,
    append: appendCategory,
    remove: removeCategory,
  } = useFieldArray({
    control,
    name: "categorySelections",
  });

  const {
    fields: topicFields,
    append: appendTopic,
    remove: removeTopic,
  } = useFieldArray({
    control,
    name: "topicSelections",
  });

  const categorySelections =
    useWatch({ control, name: "categorySelections" }) ?? [];

  const topicSelections = useWatch({ control, name: "topicSelections" }) ?? [];

  // Quiz data arrives asynchronously, so update the form after loading.
  useEffect(() => {
    reset({
      categorySelections:
        quiz.categories.length > 0
          ? quiz.categories.map((category) => ({
              id: String(category.id),
            }))
          : [{ id: "" }],

      topicSelections:
        quiz.topics.length > 0
          ? quiz.topics.map((topic) => ({
              id: String(topic.id),
            }))
          : [{ id: "" }],

      sourceId: quiz.source ? String(quiz.source.id) : "",
      status: quiz.status,
      comment: quiz.comment ?? "",
    });
  }, [quiz, reset]);

  const submit = (values: FormValues) => {
    onSubmit({
      categoryIds: values.categorySelections
        .map((item) => Number(item.id))
        .filter(Boolean),

      topicIds: values.topicSelections
        .map((item) => Number(item.id))
        .filter(Boolean),

      sourceId: values.sourceId ? Number(values.sourceId) : null,
      status: values.status,
      comment: values.comment.trim() || null,
    });
  };

  return (
    <form onSubmit={handleSubmit(submit)}>
      <Stack gap={6}>
        {/* Read-only quiz information */}
        <Box>
          <Heading
            size="2xl"
            marginBottom={4}
            background="gray.subtle"
            borderRadius={10}
          >
            Quiz information
          </Heading>

          <Grid
            templateColumns="max-content 1fr"
            columnGap={4}
            rowGap={2}
            alignItems="start"
          >
            <Text
              fontWeight="semibold"
              fontSize="xl"
              background="gray.subtle"
              borderRadius={10}
            >
              Post ID:
            </Text>
            <Text fontSize="xl">{quiz.postId}</Text>

            <Text
              fontWeight="semibold"
              fontSize="xl"
              background="gray.subtle"
              borderRadius={10}
            >
              Published:
            </Text>
            <Text fontSize="xl">{quiz.postDate}</Text>

            <Text
              fontWeight="semibold"
              fontSize="xl"
              background="gray.subtle"
              borderRadius={10}
            >
              Difficulty:
            </Text>
            <Text fontSize="xl">{quiz.difficultyLevel}</Text>

            <Text
              fontWeight="semibold"
              fontSize="xl"
              background="gray.subtle"
              borderRadius={10}
            >
              Multiple choice:
            </Text>
            <Text fontSize="xl">{quiz.multipleChoice ? "Yes" : "No"}</Text>
          </Grid>

          <Heading
            size="xl"
            marginTop={5}
            marginBottom={2}
            background="gray.subtle"
            borderRadius={10}
          >
            Question
          </Heading>
          <Text fontSize="xl">{quiz.question}</Text>

          <Heading
            size="xl"
            marginTop={4}
            marginBottom={2}
            background="gray.subtle"
            borderRadius={10}
          >
            Options
          </Heading>

          <Grid templateColumns="max-content 1fr" columnGap={4} rowGap={2}>
            {Object.entries(quiz.options).map(([key, value]) => (
              <React.Fragment key={key}>
                <Text fontWeight="semibold" fontSize="xl">
                  {key})
                </Text>
                <Text fontSize="xl">
                  {value}
                  {quiz.rightOptions.includes(key) ? " ✓" : ""}
                </Text>
              </React.Fragment>
            ))}
          </Grid>
        </Box>

        {/* Editable fields */}
        <Box>
          <Heading
            size="2xl"
            marginBottom={4}
            background="gray.subtle"
            borderRadius={10}
          >
            Quiz classification
          </Heading>

          <Stack gap={4}>
            <Fieldset.Root>
              <Fieldset.Legend fontSize="xl">Categories</Fieldset.Legend>

              <Stack gap={3} width="100%">
                {categoryFields.map((field, index) => {
                  const selectedIds = categorySelections
                    .map((item) => item.id)
                    .filter(Boolean);

                  return (
                    <Stack key={field.id} direction="row" align="center">
                      <Box flex="1">
                        <select
                          {...register(`categorySelections.${index}.id`, {
                            onChange: (event) => {
                              if (
                                event.target.value &&
                                index === categoryFields.length - 1
                              ) {
                                appendCategory({ id: "" });
                              }
                            },
                          })}
                          style={{
                            width: "100%",
                            padding: "8px",
                            borderRadius: "6px",
                          }}
                        >
                          <option value="">Select category</option>

                          {categories
                            .filter(
                              (category) =>
                                !selectedIds.includes(String(category.id)) ||
                                String(category.id) ===
                                  categorySelections[index]?.id,
                            )
                            .map((category) => (
                              <option key={category.id} value={category.id}>
                                {category.name}
                              </option>
                            ))}
                        </select>
                      </Box>

                      {categoryFields.length > 1 && (
                        <Button
                          type="button"
                          variant="outline"
                          onClick={() => removeCategory(index)}
                          fontSize="lg"
                          borderRadius={10}
                        >
                          Remove
                        </Button>
                      )}
                    </Stack>
                  );
                })}

                <Button
                  type="button"
                  variant="outline"
                  alignSelf="flex-start"
                  onClick={() => appendCategory({ id: "" })}
                  fontSize="lg"
                  borderRadius={10}
                >
                  Add category
                </Button>
              </Stack>
            </Fieldset.Root>

            <Fieldset.Root>
              <Fieldset.Legend fontSize="xl">Topics</Fieldset.Legend>

              <Stack gap={3} width="100%">
                {topicFields.map((field, index) => {
                  const selectedIds = topicSelections
                    .map((item) => item.id)
                    .filter(Boolean);

                  return (
                    <Stack key={field.id} direction="row" align="center">
                      <Box flex="1">
                        <select
                          {...register(`topicSelections.${index}.id`, {
                            onChange: (event) => {
                              if (
                                event.target.value &&
                                index === topicFields.length - 1
                              ) {
                                appendTopic({ id: "" });
                              }
                            },
                          })}
                          style={{
                            width: "100%",
                            padding: "8px",
                            borderRadius: "6px",
                          }}
                        >
                          <option value="">Select topic</option>

                          {topics
                            .filter(
                              (topic) =>
                                !selectedIds.includes(String(topic.id)) ||
                                String(topic.id) === topicSelections[index]?.id,
                            )
                            .map((topic) => (
                              <option key={topic.id} value={topic.id}>
                                {topic.name}
                              </option>
                            ))}
                        </select>
                      </Box>

                      {topicFields.length > 1 && (
                        <Button
                          type="button"
                          variant="outline"
                          onClick={() => removeTopic(index)}
                          fontSize="lg"
                          borderRadius={10}
                        >
                          Remove
                        </Button>
                      )}
                    </Stack>
                  );
                })}

                <Button
                  type="button"
                  variant="outline"
                  alignSelf="flex-start"
                  onClick={() => appendTopic({ id: "" })}
                  fontSize="lg"
                  borderRadius={10}
                >
                  Add topic
                </Button>
              </Stack>
            </Fieldset.Root>

            <Field.Root>
              <Field.Label htmlFor="source" fontSize="xl" paddingBottom={2}>
                Source
              </Field.Label>
              <select
                id="source"
                {...register("sourceId")}
                style={{
                  width: "100%",
                  padding: "8px",
                  borderRadius: "6px",
                }}
              >
                <option value="">No source</option>
                {sources.map((source) => (
                  <option key={source.id} value={source.id}>
                    {source.name}
                  </option>
                ))}
              </select>
            </Field.Root>

            <Field.Root>
              <Field.Label htmlFor="status" fontSize="xl" paddingBottom={2}>
                Status
              </Field.Label>
              <select
                id="status"
                {...register("status")}
                style={{
                  width: "100%",
                  padding: "8px",
                  borderRadius: "6px",
                }}
              >
                {statuses.map((status) => (
                  <option key={status} value={status}>
                    {status}
                  </option>
                ))}
              </select>
            </Field.Root>

            <Field.Root paddingBottom={3}>
              <Field.Label fontSize="xl" paddingBottom={1}>
                Comment
              </Field.Label>
              <Textarea
                fontSize="xl"
                {...register("comment")}
                rows={5}
                borderRadius={10}
              />
            </Field.Root>

            <Button
              type="submit"
              alignSelf="flex-start"
              variant="solid"
              colorPalette="blue"
              fontSize="2xl"
              borderRadius={10}
            >
              Save changes
            </Button>
          </Stack>
        </Box>
      </Stack>
    </form>
  );
};

export default QuizEditForm;
