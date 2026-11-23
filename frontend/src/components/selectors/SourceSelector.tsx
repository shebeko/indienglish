import { Box, Button, Menu, Image } from "@chakra-ui/react";
import { BsChevronDown } from "react-icons/bs";
import useSources from "../../hooks/sources/useSources";
import useQuizQueryStore from "../../store/quizQueryStore";
import bbcle from "../../assets/images/bbcle.jpg";
import cambridge from "../../assets/images/cambridge.jpg";
import tigrinya from "../../assets/images/bbc_tigrinya.jpg";
import eg from "../../assets/images/eg.png";
import abc_le from "../../assets/images/abc_le.png";
import we from "../../assets/images/we.jpg";
import cd from "../../assets/images/cambridge_dictionary.png";

const icons: Record<string, string> = {
  "BBC Learning English": bbcle,
  Cambridge: cambridge,
  // "British Council": bc,
  "BBC Learning English Tigrinya group": tigrinya,
  EnglishGrammar: eg,
  "ABC Australia LearnEnglish": abc_le,
  "Woodward English": we,
  "Cambridge Dictionary+Plus": cd,
};

const SourceSelector = () => {
  const { data: sources, isPending, error } = useSources();
  const selectedSourceId = useQuizQueryStore((s) => s.quizQuery.sourceId);
  const selectedSource = sources?.find(
    (source) => source.id === selectedSourceId,
  );
  const setSelectedSourceId = useQuizQueryStore((s) => s.setSourceId);

  if (error) return null;

  return (
    <Box fontSize="xs">
      <Menu.Root>
        <Menu.Trigger asChild>
          <Button variant="outline" disabled={isPending}>
            {selectedSource?.name || "Any source"}
            <BsChevronDown />
          </Button>
        </Menu.Trigger>
        <Menu.Positioner>
          <Menu.Content>
            <Menu.Item
              value="any"
              onSelect={() => setSelectedSourceId(undefined)}
            >
              Any source
            </Menu.Item>
            {sources?.map((source) => (
              <Menu.Item
                key={source.id}
                value={String(source.id)}
                onClick={() => setSelectedSourceId(source.id)}
              >
                <Image
                  src={icons[source.name]}
                  borderRadius="full"
                  boxSize="20px"
                />
                {source.name}
              </Menu.Item>
            ))}
          </Menu.Content>
        </Menu.Positioner>
      </Menu.Root>
    </Box>
  );
};

export default SourceSelector;
