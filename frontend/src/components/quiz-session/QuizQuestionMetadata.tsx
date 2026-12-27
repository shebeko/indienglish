import type Topic from "../../entities/Topic";
import type Category from "../../entities/Category";
import { Badge, Box, Flex, Stack, Text } from "@chakra-ui/react";
import ReactMarkdown from "react-markdown";

interface Props {
  metadata: QuizMetadata;
}

export interface QuizMetadata {
  comment?: string | null;
  categories?: Record<number, Category[]>;
  topics?: Topic[];
}

const QuizQuestionMetadata = ({
  metadata: { comment, categories, topics },
}: Props) => {
  return (
    <Box marginTop={{ base: 2, xl: 3 }}>
      <Stack gap={5}>
        {comment && (
          <Box marginTop={0} borderRadius="md" borderColor="border.emphasized">
            <Box
              fontSize={{ base: "xs", tablet: "md" }}
              color={{ base: "fg", _dark: "fg.muted" }}
              css={{
                "& p": {
                  marginBlock: "0",
                },
                "& ul, & ol": {
                  marginBlock: "1",
                  paddingInlineStart: "4",
                },
                "& li": {
                  marginBlock: "0",
                },
                "& h1": {
                  fontSize: { base: "lg", md: "2xl" },
                  fontWeight: "bold",
                  marginBlock: "2",
                },
                "& h2": {
                  fontSize: { base: "lg", md: "xl" },
                  fontWeight: "semibold",
                  marginBlock: "2",
                },
                "& h3": {
                  fontSize: { base: "sm", md: "lg" },
                  fontWeight: "semibold",
                  marginBlock: "1",
                },
              }}
            >
              <ReactMarkdown>{comment}</ReactMarkdown>
            </Box>
          </Box>
        )}
        {categories && Object.keys(categories).length > 0 && (
          <Stack gap={1}>
            <Text
              fontSize={{ base: "xs", md: "sm", lg: "md" }}
              fontWeight="medium"
            >
              Categories
            </Text>

            {Object.values(categories).map((path) => (
              <Text
                key={path[0].id}
                fontSize={{ base: "xs", md: "sm", lg: "md" }}
                color="fg.muted"
              >
                {[...path]
                  .reverse()
                  .map((category) => category.name)
                  .join(" → ")}
              </Text>
            ))}
          </Stack>
        )}
      </Stack>
      {topics && topics.length > 0 && (
        <Box paddingY={2}>
          <Flex wrap="wrap" gap={2}>
            {topics.map((topic) => (
              <Badge
                key={topic.id}
                variant="subtle"
                fontSize={{ base: "xs", md: "sm", lg: "md" }}
              >
                {topic.name}
              </Badge>
            ))}
          </Flex>
        </Box>
      )}
    </Box>
  );
};

export default QuizQuestionMetadata;
