import random

print("This application generates possible lock combinations; " +
"assuming that the numbers will be from 0 to 9 (inclusive). " +
"Please first enter the quantity of dials on the combination lock. " +
"And then enter how many combinations you would like to generate. ")
print() # add a visual break before prompts


def get_number_of_dials() -> int:
    """get the number of random numbers in each set"""
    number_of_digits_int = int(input("Each lock has how many dials? "))
    number_of_digits_str = number_of_digits_int
    while(number_of_digits_int < 3):
        print("This is not a valid number of dials.")
        number_of_digits_int = int(input("Each lock has how many dials? "))
        number_of_digits_str = number_of_digits_int
    return int(number_of_digits_str)

def get_how_many_to_list() -> int:
    """get the number of values to show"""
    number_to_generate_str = input(
    "How many combinations should I generate? ")
    return int(number_to_generate_str)

def format_number(numb:int) -> str:
    """format the number for better output"""
    return format(numb,"0>1") +' '

def get_number(min:int, max:int)-> int:
    """get a random number inclusive"""
    new_num = random.randrange(min, max + 1)
    return new_num

def next_combo_number(num_of_sets: int) -> str:
    """build a lotto number of the correct size"""
    combo_number = ""
    for part in range(num_of_sets):
        new_part = get_number(0,9)
        number_formatted = format_number(new_part)
        combo_number += number_formatted
    return combo_number


# get the number of random numbers in each set
number_of_digits = get_number_of_dials()
number_to_generate = get_how_many_to_list()
print("---------------------------------")
for number in range(number_to_generate):
    new_combo_number = next_combo_number(number_of_digits)
    print("Number " + str(number + 1 ) +':', new_combo_number)
    
print("---------------------------------")
print(number_to_generate, "random combination were generated")
