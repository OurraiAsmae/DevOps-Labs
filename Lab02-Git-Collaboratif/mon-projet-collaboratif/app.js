/**
 * Retourne un message de salutation personnalisé.
 * @param {string} nom - Le prénom ou nom de la personne à saluer.
 * @returns {string} Le message de bienvenue.
 */
function saluer(nom) {
  return `Bonjour, ${nom} !`;
}

/**
 * Compte le nombre de mots dans une chaîne de caractères.
 * @param {string} texte - Le texte à analyser.
 * @returns {number} Le nombre de mots.
 */
function compterMots(texte) {
  return texte.split(" ").length;
}

console.log(saluer("Alice"));
console.log("Nombre de mots :", compterMots("Bonjour le monde"));
