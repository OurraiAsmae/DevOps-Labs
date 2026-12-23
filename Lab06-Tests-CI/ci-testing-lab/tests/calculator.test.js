const { add, subtract, multiply } = require('../src/calculator');

describe('Calculator', () => {
  test('addition de deux nombres positifs', () => {
    expect(add(2, 3)).toBe(5);
  });

  test('soustraction de deux nombres', () => {
    expect(subtract(10, 4)).toBe(6);
  });

  test('multiplication fonctionnelle', () => {
    expect(multiply(2, 3)).toBe(6);
  });
});
