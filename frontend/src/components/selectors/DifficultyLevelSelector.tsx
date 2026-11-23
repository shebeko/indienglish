import { Box, Button, Menu } from "@chakra-ui/react";
import { BsChevronDown } from "react-icons/bs";
import useQuizQueryStore from "../../store/quizQueryStore";
import dLevels from "../../data/difficulty_levels";
import DifficultyBadge from "../ui/DifficultyBadge";

const DifficultyLevelSelector = () => {
  const selectedLevel = useQuizQueryStore((s) => s.quizQuery.level);
  const setSelectedLevel = useQuizQueryStore((s) => s.setLevel);

  return (
    <Box fontSize="xs">
      <Menu.Root>
        <Menu.Trigger asChild>
          <Button variant="outline">
            {selectedLevel?.alias || "Any level"}
            <BsChevronDown />
          </Button>
        </Menu.Trigger>
        <Menu.Positioner>
          <Menu.Content>
            <Menu.Item value="any" onSelect={() => setSelectedLevel(undefined)}>
              Any level
            </Menu.Item>
            {dLevels?.map((level) => (
              <Menu.Item
                value={level.name}
                onClick={() => setSelectedLevel(level)}
                key={level.name}
              >
                <DifficultyBadge lvl={level.name} variant="text" />
              </Menu.Item>
            ))}
          </Menu.Content>
        </Menu.Positioner>
      </Menu.Root>
    </Box>
  );
};

export default DifficultyLevelSelector;
