// Inventory.js
import React from 'react';
import {useDeletePokemon, usePokemonList, useSummonPokemon, useUpgradeSkill} from "../lib/pokemon.js";

const Inventory = () => {
    const token = localStorage.getItem('token');

    const { data: pokemonList, isLoading, isError, error } = usePokemonList(token);
    const { mutate: summon, isLoading: isSummoning } = useSummonPokemon(token);
    const { mutate: upgrade, isLoading: isUpgrading } = useUpgradeSkill(token);
    const { mutate: deletePokemonMutation, isLoading: isDeleting } = useDeletePokemon(token);

    if (!token) {
        window.location.href = '/login';
        return null;
    }

    if (isLoading) return <div>Loading...</div>;
    if (isError) return <div>Error: {error.message}</div>;

    const handleSummon = () => {
        summon();
    };

    const handleUpgradeSkill = (pokemonId, skillNum) => {
        upgrade({ pokemonId, skillNum });
    };

    const handleDeletePokemon = (pokemonId) => {
        deletePokemonMutation(pokemonId);
    };

    return (
        <div className="min-h-screen p-5 flex flex-col items-center">
            <h1 className="text-2xl font-bold mb-5">Your Pokemon Inventory</h1>
            <div className="flex flex-row gap-4">
            <button
                onClick={handleSummon}
                className="mb-5 bg-red-500 text-white px-4 py-2 rounded hover:bg-red-600"
                disabled={isSummoning}
            >
                {isSummoning ? 'Summoning...' : 'Summon New Pokemon'}
            </button>
            </div>
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4 p-16">
                {pokemonList?.map((pokemon, index) => (
                    <div key={index} className="bg-white p-4 shadow-lg rounded-lg text-center">
                        <button className="bg-red-500 flex absolute p-2" onClick={() => handleDeletePokemon(pokemon.id)} disabled={isDeleting}>Delete</button>
                        <img src={pokemon.image} alt={pokemon.name} className="w-full rounded aspect-square" />
                        <h3 className="text-xl font-bold mt-2">{pokemon.name}</h3>
                        <p className="text-gray-600">{pokemon.element.toUpperCase()}</p>
                        <div className="mt-2">
                            <p>HP: {pokemon.hp}</p>
                            <p>ATK: {pokemon.atk}</p>
                            <p>DEF: {pokemon.def}</p>
                            <p>VIT: {pokemon.vit}</p>
                        </div>
                        <div className="mt-4 text-left">
                            <h4 className="text-lg font-bold">Skills {pokemon.availableSkillPoints > 0 && `(${pokemon.availableSkillPoints} Skill points available)`}</h4>
                            {pokemon.skills.map((skill, skillIndex) => (
                                <div key={skillIndex} className="bg-gray-200 p-2 rounded mt-2 flex flex-row">
                                    <div className="flex flex-col flex-1">
                                        <p><strong>Skill {skill.num}</strong></p>
                                        <p>Damage: {skill.dmg}</p>
                                        <p>Ratio: {skill.ratio.percent}% {skill.ratio.stat.toUpperCase()}</p>
                                        <p>Cooldown: {skill.cooldown}s</p>
                                        <p>Level: {skill.currentLvl}/{skill.lvlMax}</p>
                                    </div>
                                    {skill.currentLvl < skill.lvlMax && pokemon.availableSkillPoints > 0 && (
                                        <div className="flex-1">
                                            <button
                                                onClick={() => handleUpgradeSkill(pokemon.id, skill.num)}
                                                className="bg-red-300 text-white px-2 py-1 rounded hover:bg-red-600 w-full h-full"
                                                disabled={isUpgrading}
                                            >
                                                +
                                            </button>
                                        </div>
                                    )}
                                </div>
                            ))}
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default Inventory;