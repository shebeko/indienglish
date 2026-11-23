import { Box, Button, Menu, Text } from "@chakra-ui/react";
import { BsChevronDown } from "react-icons/bs";

import useEditorQueryStore from "../../store/editorStore";
import statuses, { statusColorMap } from "../../entities/Status";

const StatusSelector = () => {
  const selectedStatus = useEditorQueryStore((s) => s.editorQuery.status);
  const setStatus = useEditorQueryStore((s) => s.setStatus);

  return (
    <Box fontSize="xs">
      <Menu.Root>
        <Menu.Trigger asChild>
          <Button variant="outline" borderRadius={10}>
            {selectedStatus || "Any status"}
            <BsChevronDown />
          </Button>
        </Menu.Trigger>
        <Menu.Positioner>
          <Menu.Content>
            <Menu.Item value="any" onSelect={() => setStatus(undefined)}>
              Any status
            </Menu.Item>
            {statuses.map((status) => (
              <Menu.Item
                value={status}
                onSelect={() => setStatus(status)}
                key={status}
              >
                <Text color={statusColorMap[status]}>{status}</Text>
              </Menu.Item>
            ))}
          </Menu.Content>
        </Menu.Positioner>
      </Menu.Root>
    </Box>
  );
};

export default StatusSelector;
