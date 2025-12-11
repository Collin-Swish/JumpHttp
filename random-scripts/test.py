characters = [
    '>',
    '<',
    '+',
    '-',
    ',',
    '[',
    ']'
]

def print_bits(c):
    code = ord(c)
    mask = 1 << 8
    while mask > 0:
        print(1 if (code & mask) != 0 else 0, end='')
        mask >>= 1

for i in characters:
    print(i, ": ", end='')
    print_bits(i)
    print()