import sys
import time
from pathlib import Path


def solve(input_path: str) -> int:
    """Solve part 1 of the puzzle."""
    lines = Path(input_path).read_text().strip().split("\n")

    blocks = []
    
    in_grid_counter = 0
    for i in range(0, len(lines), 5):
        if lines[i] != f"{in_grid_counter}:":
            break
            
        block = []
        block.append(list(lines[i + 1]))
        block.append(list(lines[i + 2]))
        block.append(list(lines[i + 3]))
        
        blocks.append(block)
        in_grid_counter += 1
        
    fits = 0
    for i in range(len(lines) - 1, -1, -1):
        if lines[i] == '':
            break
        
        splits = lines[i].split(':')
        tx, ty = tuple(map(int, splits[0].split('x')))
        values = list(map(int, splits[1].split()))
        
        total_area = tx * ty
        total_blocks = sum(values)
        
        total_blocks_area = (3 * 3) * total_blocks
        
        if total_blocks_area <= total_area:
            fits += 1
    
        
    return fits


def main() -> None:
    start = time.perf_counter()
    result = solve("inputs/input.txt")
    elapsed = (time.perf_counter() - start) * 1000
    print(result)
    print(f"Runtime: {elapsed:.2f}ms", file=sys.stderr)


if __name__ == "__main__":
    main()
