# RubixEncryption

A Java-based encryption tool that uses a matrix-based cipher system with customizable directional shifts to encrypt and decrypt plaintext messages.

## Overview

RubixEncryption implements a unique encryption algorithm that:
1. Places plaintext into a 100x100 character matrix
2. Fills remaining spaces with random uppercase letters for obfuscation
3. Applies a series of directional shifts (left, right, up, down) in a user-defined order
4. Automatically decrypts using the inverse operation sequence

## Features

- **Matrix-based encryption**: Uses a 100x100 character grid for enhanced security
- **Customizable shift operations**: Define your own encryption key using combinations of:
  - Left shifts
  - Right shifts
  - Up shifts
  - Down shifts
- **Custom shift ordering**: Specify the exact sequence of shift operations
- **Random padding**: Fills unused matrix space with random characters to obscure message length
- **Automatic decryption**: Reverses the encryption process using inverse operations
- **Case protection**: Optional uppercase conversion for consistent encryption
- **Wrapping**: Wrapping of characters to the other side of the matrix

## How It Works

### Encryption Process

1. **Input**: User enters plaintext message
2. **Matrix Population**: Characters are placed row-by-row into a 100x100 matrix
3. **Random Padding**: Remaining cells are filled with random uppercase letters (A-Z)
4. **Shift Application**: User-defined shifts are applied in the specified order
5. **Output**: Encrypted matrix is displayed

### Decryption Process

The decryption automatically:
- Reverses the shift order
- Inverts each shift direction (left↔right, up↔down)
- Processes the matrix from end to beginning
- Restores the original plaintext

## Usage

### Running the Program

```bash
javac src/Main.java
java -cp src Main
```

### Interactive Prompts

1. **Enter plaintext**: Type your message to encrypt
2. **Case protection**: Enter `1` for uppercase conversion, or any other number to keep original case
3. **Define encryption key**:
   - Number of left shifts
   - Number of right shifts
   - Number of up shifts
   - Number of down shifts
4. **Shift order**: Enter a sequence using:
   - `0` = Left
   - `1` = Right
   - `2` = Up
   - `3` = Down
   
   Example: `203102031` means: Up, Down, Left, Right, Up, Down, Up, Down, Left

### Example Session

```
Enter Line of Plaintext: 
Hello World
Enter '1' for UPPERCASE Protection. Keep undercase for testing
1
Pre-Encrypted Array:
[100x100 matrix displayed]
Enter Key to Encrypt
# of Left Shifts: 
5
# of Right Shifts: 
3
# of Up Shifts: 
7
# of Down Shifts: 
2
Enter Shift Order: 
Left(0)    Right(1)    Up(2)   Down(3)
E.x 203102031
0123
Encrypted Array:
[Encrypted 100x100 matrix displayed]
Beginning Decryption using inverse order and shifts: 
Decrypted Array
[Original 100x100 matrix restored]
```

## Security Considerations

For proper encryption, the author recommends:
- At least one vertical shift (up or down)
- At least one horizontal shift (left or right)
- Avoid predictable patterns in shift sequences
- Mix even and odd shift numbers

## Technical Details

- **Language**: Java
- **Matrix Size**: 100x100 characters (10,000 total cells)
- **Maximum Message Length**: 10,000 characters
- **Padding Characters**: Random uppercase letters (A-Z, ASCII 65-90)

## Project Structure

```
RubixEncryption/
├── src/
│   └── Main.java          # Main encryption/decryption logic
├── out/                   # Compiled output (gitignored)
├── .gitignore
└── README.md
```

## Methods

### Core Functions

- `encryptArray()`: Applies shift operations in forward order
- `decrypt()`: Applies inverse shift operations in reverse order
- `leftShift()`: Shifts row elements to the left
- `rightShift()`: Shifts row elements to the right
- `upShift()`: Shifts column elements upward
- `downShift()`: Shifts column elements downward

## Author

**Joseph Taddeo** - [@josephtaddeo](https://github.com/josephtaddeo)

## License

This project is available for educational purposes.

## Future Enhancements

Potential improvements could include:
- Variable matrix sizes
- File input/output support
- Key storage and management
- GUI interface
- Additional cipher modes
- Performance optimizations for large texts

At suitably large enough matrix sizes the encryption protects against frequency analysis attacks. 