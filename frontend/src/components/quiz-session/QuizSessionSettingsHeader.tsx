import type { QuizSessionSettings } from "../../dto/session/QuizSessionResults";
import { Badge, Box, Heading, HStack, Stack, Text } from "@chakra-ui/react";
import DifficultyBadge from "../ui/DifficultyBadge";

interface Props {
  settings: QuizSessionSettings;
}

const QuizSessionSettingsHeader = ({
  settings: { categories, source, level },
}: Props) => {
  return (
    <Box
      background="surface.secondary"
      borderRadius="lg"
      width="fit-content"
      maxWidth="100%"
    >
      <Stack gap={2}>
        <Heading size="2xl">Quiz settings</Heading>

        <HStack justify="space-between" align="start" gap={10}>
          <Text color="fg.muted" fontSize="sm">
            Categories
          </Text>

          <HStack justify="end" wrap="wrap" gap={1}>
            {categories.length > 0 ? (
              categories.map((category) => (
                <Badge key={category.id}>{category.name}</Badge>
              ))
            ) : (
              <Badge colorPalette="gray">Any</Badge>
            )}
          </HStack>
        </HStack>

        <HStack justify="space-between" align="center" gap={10}>
          <Text color="fg.muted" fontSize="sm">
            Difficulty
          </Text>

          <DifficultyBadge lvl={level} colorPalette="gray" />
        </HStack>

        <HStack justify="space-between" align="center" gap={10}>
          <Text color="fg.muted" fontSize="sm">
            Source
          </Text>

          <Badge colorPalette="gray">{source?.name ?? "Any"}</Badge>
        </HStack>
      </Stack>
    </Box>
  );
};

export default QuizSessionSettingsHeader;
