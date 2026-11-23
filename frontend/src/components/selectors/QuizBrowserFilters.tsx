import { Stack } from "@chakra-ui/react";
import SearchInput from "../ui/SearchInput";
import StatusSelector from "./StatusSelector";
import useEditorQueryStore from "../../store/editorStore";

const QuizBrowserFilters = () => {
  const setSearchText = useEditorQueryStore((s) => s.setSearchText);

  return (
    <Stack>
      <SearchInput onSearch={(text) => setSearchText(text)} />
      <StatusSelector />
    </Stack>
  );
};

export default QuizBrowserFilters;
