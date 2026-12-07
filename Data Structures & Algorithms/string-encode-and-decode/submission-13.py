class Solution:

    def encode(self, strs: List[str]) -> str:

        encryption = []

        for s in strs:
            encryption.append(str(len(s)) + "#" + s)        

        return "".join(encryption)

    def decode(self, s: str) -> List[str]:

        idx = 0

        res = []

        while idx < len(s):

            delimiter = s.find("#")

            size = int(s[0: delimiter]);

            word_start = delimiter + 1
            word_end = word_start + size

            res.append(s[word_start: word_end])

            s = s[word_end:]

        return res




