package com.example.aksharadeepatutor.data.repository

import com.example.aksharadeepatutor.data.model.ChapterContent
import com.example.aksharadeepatutor.data.model.Question

object ChemistryContent {

    private fun q(text: String, o1: String, o2: String, o3: String, o4: String, ans: Int) = 
        Question(text, listOf(o1, o2, o3, o4), ans)

    private val ch1 = listOf(
        q("What is the smallest unit of an element?", "Atom", "Molecule", "Proton", "Cell", 0),
        q("Who discovered the electron?", "J.J. Thomson", "Rutherford", "Bohr", "Dalton", 0),
        q("What is the charge of a neutron?", "Neutral", "Positive", "Negative", "Variable", 0),
        q("The atomic number represents the number of:", "Protons", "Neutrons", "Electrons", "Nucleons", 0),
        q("Isotopes have the same number of protons but different number of:", "Neutrons", "Electrons", "Quarks", "Positrons", 0),
        q("Who proposed the planetary model of the atom?", "Bohr", "Rutherford", "Thomson", "Chadwick", 0),
        q("What is the mass number of an atom?", "Protons + Neutrons", "Protons + Electrons", "Neutrons", "Protons", 0),
        q("Which subatomic particle is the lightest?", "Electron", "Proton", "Neutron", "Alpha particle", 0),
        q("What is a molecule?", "Two or more atoms bonded", "A single atom", "A subatomic particle", "An ion", 0),
        q("What is H2O?", "Water molecule", "Hydrogen atom", "Oxygen atom", "Hydrogen peroxide", 0),
        q("Who discovered the nucleus via the gold foil experiment?", "Rutherford", "Thomson", "Bohr", "Curie", 0),
        q("Which particle is found orbiting the nucleus?", "Electron", "Proton", "Neutron", "Positron", 0),
        q("Carbon-12 and Carbon-14 are examples of:", "Isotopes", "Ions", "Isomers", "Isobars", 0),
        q("What is the atomic number of Hydrogen?", "1", "2", "0", "1.008", 0),
        q("What is an ion?", "Charged atom/molecule", "Neutral atom", "Isotope", "Noble gas", 0),
        q("Cation is a ___ charged ion.", "Positively", "Negatively", "Neutrally", "Variably", 0),
        q("Anion is formed by:", "Gaining electrons", "Losing electrons", "Gaining protons", "Losing protons", 0),
        q("What is the chemical formula for carbon dioxide?", "CO2", "CO", "C2O", "CO3", 0),
        q("O2 is a:", "Diatomic molecule", "Monatomic gas", "Compound", "Mixture", 0),
        q("What holds atoms together in a molecule?", "Chemical bonds", "Gravity", "Magnetic force", "Strong nuclear force", 0),
        q("Atomic mass is largely determined by:", "Protons and Neutrons", "Electrons only", "Neutrons only", "Protons and Electrons", 0),
        q("The law of conservation of mass was formulated by:", "Lavoisier", "Dalton", "Mendeleev", "Bohr", 0),
        q("A mole contains how many entities?", "6.022 x 10^23", "3.14", "100", "1.6 x 10^-19", 0),
        q("Who formulated the modern atomic theory?", "John Dalton", "Aristotle", "Democritus", "Newton", 0),
        q("What is the nucleus made of?", "Protons and Neutrons", "Electrons and Protons", "Electrons only", "Neutrons only", 0)
    )

    private val ch2 = listOf(
        q("Who is considered the father of the periodic table?", "Mendeleev", "Moseley", "Bohr", "Lavoisier", 0),
        q("The modern periodic table is ordered by:", "Atomic number", "Atomic mass", "Number of neutrons", "Alphabetical order", 0),
        q("Horizontal rows in the periodic table are called:", "Periods", "Groups", "Families", "Blocks", 0),
        q("Vertical columns are called:", "Groups", "Periods", "Series", "Rows", 0),
        q("Group 1 elements are known as:", "Alkali metals", "Alkaline earth metals", "Halogens", "Noble gases", 0),
        q("Group 17 elements are known as:", "Halogens", "Noble gases", "Chalcogens", "Actinides", 0),
        q("Group 18 elements are known as:", "Noble gases", "Halogens", "Alkali metals", "Transition metals", 0),
        q("Which is the lightest element?", "Hydrogen", "Helium", "Lithium", "Oxygen", 0),
        q("Which element is a liquid at room temperature?", "Mercury", "Gold", "Iron", "Sodium", 0),
        q("Transition metals are located in which block?", "d-block", "s-block", "p-block", "f-block", 0),
        q("Lanthanides and Actinides are in which block?", "f-block", "d-block", "p-block", "s-block", 0),
        q("As you go down a group, atomic radius:", "Increases", "Decreases", "Stays same", "Fluctuates", 0),
        q("As you go across a period from left to right, atomic radius:", "Decreases", "Increases", "Stays same", "Increases then decreases", 0),
        q("Ionization energy generally ___ across a period.", "Increases", "Decreases", "Remains constant", "Drops to zero", 0),
        q("Which element is the most electronegative?", "Fluorine", "Oxygen", "Chlorine", "Nitrogen", 0),
        q("Metals are generally found on the ___ side.", "Left", "Right", "Top", "Bottom", 0),
        q("Non-metals are generally found on the ___ side.", "Right", "Left", "Bottom", "Middle", 0),
        q("Elements on the staircase line are called:", "Metalloids", "Transition metals", "Halogens", "Lanthanides", 0),
        q("What is the atomic number of Carbon?", "6", "12", "14", "8", 0),
        q("Which is a noble gas?", "Argon", "Chlorine", "Nitrogen", "Oxygen", 0),
        q("How many periods are there in the standard periodic table?", "7", "8", "6", "9", 0),
        q("Which halogen is a liquid at room temp?", "Bromine", "Iodine", "Chlorine", "Fluorine", 0),
        q("What property did Mendeleev use to order his table?", "Atomic mass", "Atomic number", "Density", "Color", 0),
        q("Alkaline earth metals are in Group ___.", "2", "1", "3", "13", 0),
        q("What is the chemical symbol for Gold?", "Au", "Ag", "Go", "Gd", 0)
    )

    private val ch3 = listOf(
        q("What electrons are involved in bonding?", "Valence electrons", "Core electrons", "All electrons", "Protons", 0),
        q("A covalent bond involves:", "Sharing electrons", "Transferring electrons", "Pooling electrons", "Destroying electrons", 0),
        q("An ionic bond involves:", "Transfer of electrons", "Sharing electrons", "Metallic pooling", "Van der Waals forces", 0),
        q("What type of bond forms between two non-metals?", "Covalent", "Ionic", "Metallic", "Hydrogen", 0),
        q("What type of bond forms between a metal and non-metal?", "Ionic", "Covalent", "Metallic", "Polar covalent", 0),
        q("What rule states atoms want 8 valence electrons?", "Octet rule", "Duet rule", "Hund's rule", "Pauli exclusion", 0),
        q("In NaCl, what is the charge of Na?", "+1", "-1", "+2", "0", 0),
        q("In a polar covalent bond, electrons are shared:", "Unequally", "Equally", "Transferred completely", "Not shared at all", 0),
        q("Which molecule has a non-polar covalent bond?", "O2", "H2O", "HCl", "NH3", 0),
        q("Which molecule has a triple bond?", "N2", "O2", "H2", "Cl2", 0),
        q("A single covalent bond contains how many electrons?", "2", "1", "4", "6", 0),
        q("A double bond contains how many electrons?", "4", "2", "6", "8", 0),
        q("Water (H2O) exhibits what type of intermolecular force?", "Hydrogen bonding", "London dispersion", "Ionic", "Metallic", 0),
        q("Metallic bonding is often described as a:", "Sea of electrons", "Crystal lattice of anions", "Unequal sharing", "Transfer of protons", 0),
        q("Which bond is the strongest?", "Triple", "Double", "Single", "Hydrogen", 0),
        q("What is the shape of a water molecule?", "Bent", "Linear", "Tetrahedral", "Trigonal planar", 0),
        q("What is the shape of methane (CH4)?", "Tetrahedral", "Square planar", "Linear", "Bent", 0),
        q("VSEPR theory is used to predict:", "Molecular shape", "Electronegativity", "Atomic mass", "Isotopes", 0),
        q("Which element does not follow the octet rule?", "Hydrogen", "Carbon", "Oxygen", "Nitrogen", 0),
        q("What is the electronegativity difference for an ionic bond?", "Greater than 1.7", "Less than 0.4", "Between 0.4 and 1.7", "Exactly 0", 0),
        q("Dipole-dipole interactions occur between:", "Polar molecules", "Nonpolar molecules", "Ions", "Atoms", 0),
        q("The weakest intermolecular force is:", "London dispersion", "Hydrogen bond", "Dipole-dipole", "Ion-dipole", 0),
        q("Which compound is held by ionic bonds?", "NaCl", "H2O", "CO2", "CH4", 0),
        q("Which compound has a giant covalent structure?", "Diamond", "Water", "Salt", "Methane", 0),
        q("A coordinate covalent bond is when:", "One atom provides both shared electrons", "Electrons are transferred", "No electrons are shared", "Metals bond", 0)
    )

    private val ch4 = listOf(
        q("What does stoichiometry study?", "Quantitative relationships in reactions", "Rates of reactions", "Heat changes", "Atomic structure", 0),
        q("What is Avogadro's number?", "6.022 x 10^23", "3.0 x 10^8", "9.81", "1.6 x 10^-19", 0),
        q("Molar mass is usually expressed in:", "g/mol", "kg/mol", "amu", "liters", 0),
        q("How many moles is 12g of Carbon-12?", "1 mole", "12 moles", "0.5 moles", "2 moles", 0),
        q("In the equation 2H2 + O2 -> 2H2O, what is the mole ratio of H2 to H2O?", "1:1 (or 2:2)", "2:1", "1:2", "4:2", 0),
        q("What is the limiting reactant?", "The reactant consumed first", "The reactant left over", "The product formed", "The catalyst", 0),
        q("Theoretical yield is:", "Max amount of product possible", "Actual amount obtained", "Amount of reactant used", "Percentage of error", 0),
        q("Percent yield is calculated by:", "(Actual/Theoretical) * 100", "(Theoretical/Actual) * 100", "Actual - Theoretical", "Theoretical - Actual", 0),
        q("What is the molar mass of H2O?", "18 g/mol", "16 g/mol", "20 g/mol", "10 g/mol", 0),
        q("At STP, 1 mole of an ideal gas occupies:", "22.4 L", "1 L", "10 L", "24 L", 0),
        q("What does STP stand for?", "Standard Temperature and Pressure", "Standard Time and Place", "System Thermal Pressure", "Static Temp and Pressure", 0),
        q("Balance: _N2 + _H2 -> 2NH3. What goes in the blanks?", "1, 3", "2, 3", "1, 2", "3, 1", 0),
        q("Balance: CH4 + _O2 -> CO2 + 2H2O", "2", "1", "3", "4", 0),
        q("How many grams of O2 are in 1 mole?", "32g", "16g", "8g", "64g", 0),
        q("What is the empirical formula of C6H12O6?", "CH2O", "CHO", "C2H4O2", "C6H12O6", 0),
        q("Molecular formula is a whole number multiple of the:", "Empirical formula", "Structural formula", "Atomic mass", "Mole ratio", 0),
        q("If 2 moles of H2 react with 1 mole of O2, how many moles of H2O form?", "2", "1", "3", "4", 0),
        q("Molarity (M) is defined as:", "Moles of solute / Liters of solution", "Moles / kg of solvent", "Grams / Liter", "Volume / Volume", 0),
        q("Molality (m) is defined as:", "Moles of solute / kg of solvent", "Moles / Liter", "Grams / Liter", "Moles / Moles", 0),
        q("What is the mass of 0.5 moles of NaCl? (Na=23, Cl=35.5)", "29.25g", "58.5g", "14.6g", "100g", 0),
        q("How many atoms are in 1 mole of Helium?", "6.022 x 10^23", "2", "4", "1.2 x 10^24", 0),
        q("In a balanced equation, mass of reactants equals:", "Mass of products", "Volume of products", "Moles of products", "Zero", 0),
        q("To convert from grams to moles, you:", "Divide by molar mass", "Multiply by molar mass", "Multiply by Avogadro", "Divide by Avogadro", 0),
        q("To convert from moles to atoms, you:", "Multiply by Avogadro's number", "Divide by Avogadro", "Multiply by molar mass", "Divide by 22.4", 0),
        q("An excess reactant is:", "The reactant that is left over", "The one consumed first", "The catalyst", "The solvent", 0)
    )

    private val ch5 = listOf(
        q("What are the three main states of matter?", "Solid, Liquid, Gas", "Plasma, Bose-Einstein, Liquid", "Gas, Plasma, Solid", "Liquid, Gas, Plasma", 0),
        q("Which state has a definite shape and volume?", "Solid", "Liquid", "Gas", "Plasma", 0),
        q("Which state has a definite volume but takes the shape of its container?", "Liquid", "Solid", "Gas", "Plasma", 0),
        q("Which state expands to fill its container?", "Gas", "Liquid", "Solid", "Bose-Einstein condensate", 0),
        q("What is the phase change from solid to liquid?", "Melting", "Freezing", "Boiling", "Sublimation", 0),
        q("What is the phase change from liquid to gas?", "Evaporation/Boiling", "Condensation", "Sublimation", "Deposition", 0),
        q("What is the phase change from gas to liquid?", "Condensation", "Evaporation", "Freezing", "Melting", 0),
        q("What is the phase change from solid directly to gas?", "Sublimation", "Deposition", "Melting", "Condensation", 0),
        q("What is the phase change from gas directly to solid?", "Deposition", "Sublimation", "Freezing", "Melting", 0),
        q("What is an ionized gas called?", "Plasma", "Liquid", "Solid", "Vapor", 0),
        q("In which state are particles packed most tightly?", "Solid", "Liquid", "Gas", "Plasma", 0),
        q("Boyle's Law relates:", "Pressure and Volume", "Temperature and Volume", "Pressure and Temperature", "Volume and Moles", 0),
        q("Charles's Law relates:", "Volume and Temperature", "Pressure and Volume", "Pressure and Temperature", "Moles and Volume", 0),
        q("What is the Ideal Gas Law equation?", "PV = nRT", "P1V1 = P2V2", "V1/T1 = V2/T2", "PT = P1+P2", 0),
        q("Absolute zero is:", "0 Kelvin", "0 Celsius", "0 Fahrenheit", "273 Kelvin", 0),
        q("What happens to particle motion at absolute zero?", "It theoretically stops", "It reaches maximum speed", "Particles turn to liquid", "Particles disappear", 0),
        q("Which state is highly compressible?", "Gas", "Liquid", "Solid", "Crystal", 0),
        q("Surface tension is a property of which state?", "Liquid", "Gas", "Solid", "Plasma", 0),
        q("Viscosity is the resistance to:", "Flow", "Compression", "Heat", "Expansion", 0),
        q("A crystal lattice is a characteristic of:", "Crystalline solids", "Amorphous solids", "Liquids", "Gases", 0),
        q("Glass is an example of an:", "Amorphous solid", "Crystalline solid", "Supercooled liquid", "Both A and C", 3),
        q("Evaporation occurs at:", "The surface of the liquid", "The bottom of the liquid", "Throughout the liquid", "Only at boiling point", 0),
        q("Boiling occurs:", "Throughout the liquid", "Only at the surface", "At room temperature", "In solids", 0),
        q("The triple point is where:", "All 3 phases coexist in equilibrium", "Solid melts", "Liquid boils", "Gas condenses", 0),
        q("What happens to pressure if volume decreases at constant temperature? (Boyle's Law)", "Increases", "Decreases", "Stays same", "Becomes zero", 0)
    )

    private val ch6 = listOf(
        q("An Arrhenius acid produces what in water?", "H+ ions", "OH- ions", "Cl- ions", "Na+ ions", 0),
        q("An Arrhenius base produces what in water?", "OH- ions", "H+ ions", "O2 gas", "H2 gas", 0),
        q("A Bronsted-Lowry acid is a:", "Proton donor", "Proton acceptor", "Electron pair donor", "Electron pair acceptor", 0),
        q("A Bronsted-Lowry base is a:", "Proton acceptor", "Proton donor", "Electron pair donor", "Electron pair acceptor", 0),
        q("A Lewis acid is an:", "Electron pair acceptor", "Electron pair donor", "Proton donor", "Proton acceptor", 0),
        q("A Lewis base is an:", "Electron pair donor", "Electron pair acceptor", "Proton donor", "Proton acceptor", 0),
        q("What is the pH of a neutral solution at 25C?", "7", "0", "14", "1", 0),
        q("A pH less than 7 is:", "Acidic", "Basic", "Neutral", "Alkaline", 0),
        q("A pH greater than 7 is:", "Basic (Alkaline)", "Acidic", "Neutral", "Saline", 0),
        q("What is the pH of 0.1M HCl?", "1", "0", "7", "13", 0),
        q("pH is calculated as:", "-log[H+]", "log[H+]", "-log[OH-]", "14 - pOH", 0),
        q("pOH + pH at 25C equals:", "14", "7", "1", "0", 0),
        q("Which of these is a strong acid?", "HCl", "CH3COOH", "HF", "H2CO3", 0),
        q("Which of these is a weak acid?", "Acetic acid", "Nitric acid", "Sulfuric acid", "Hydrobromic acid", 0),
        q("Which of these is a strong base?", "NaOH", "NH3", "Al(OH)3", "CH3NH2", 0),
        q("What forms when an acid reacts with a base?", "Salt and Water", "Hydrogen gas", "Oxygen gas", "Precipitate", 0),
        q("This reaction (acid + base -> salt + water) is called:", "Neutralization", "Oxidation", "Reduction", "Combustion", 0),
        q("A substance that changes color depending on pH is an:", "Indicator", "Catalyst", "Buffer", "Electrolyte", 0),
        q("Phenolphthalein in an acidic solution is:", "Colorless", "Pink", "Red", "Blue", 0),
        q("Litmus paper turns ___ in base.", "Blue", "Red", "Green", "Yellow", 0),
        q("Litmus paper turns ___ in acid.", "Red", "Blue", "Green", "Yellow", 0),
        q("A solution that resists changes in pH is a:", "Buffer", "Indicator", "Standard", "Titrant", 0),
        q("The conjugate base of HCl is:", "Cl-", "H2Cl+", "OH-", "H+", 0),
        q("The conjugate acid of NH3 is:", "NH4+", "NH2-", "H+", "OH-", 0),
        q("Amphoteric substances can act as:", "Both an acid and a base", "Only an acid", "Only a base", "Neither", 0)
    )

    val chapters = listOf(
        ChapterContent(1, "Atoms and Molecules", "https://www.youtube.com/watch?v=FSyAehMdpyI", ch1),
        ChapterContent(2, "Periodic Table", "https://www.youtube.com/watch?v=0RRVV4Diomg", ch2),
        ChapterContent(3, "Chemical Bonds", "https://www.youtube.com/watch?v=QXT4OVM4vXI", ch3),
        ChapterContent(4, "Stoichiometry", "https://www.youtube.com/watch?v=UL1jmJaUkaQ", ch4),
        ChapterContent(5, "States of Matter", "https://www.youtube.com/watch?v=VDT1TOVmNUI", ch5),
        ChapterContent(6, "Acids and Bases", "https://www.youtube.com/watch?v=vt8fB3MFzLk", ch6)
    )
}
