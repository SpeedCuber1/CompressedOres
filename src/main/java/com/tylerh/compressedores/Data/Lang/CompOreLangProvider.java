package com.tylerh.compressedores.Data.Lang;

import com.tylerh.compressedores.Util.EnumCriterionCompOres;
import com.tylerh.compressedores.Util.EnumLevel;
import com.tylerh.compressedores.Util.ModInfo;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class CompOreLangProvider extends LanguageProvider
{
    public CompOreLangProvider(PackOutput output)
    {
        super(output, ModInfo.MOD_ID,"en_us");
    }

    @Override
    protected void addTranslations()
    {
        addBlocks();
        addAdvancementCreativeTab();
    }
    private void addBlocks()
    {
        for(EnumCriterionCompOres ores : EnumCriterionCompOres.values())
        {
            for(EnumLevel level : EnumLevel.values())
            {
                String displayName;
                if(level.getMetadata() == 0)
                {
                    displayName = level.getDisplay() + " " + ores.getDisplay();
                    switch (ores.getDisplay())
                    {
                        case "Amethyst" -> {
                            add(ModInfo.amethystBlocks[0], displayName);
                        }
                        case "Andesite" -> {
                            add(ModInfo.andesiteBlocks[0], displayName);
                        }
                        case "Basalt" -> {
                            add(ModInfo.basaltBlocks[0], displayName);
                        }
                        case "Blackstone" -> {
                            add(ModInfo.blackstoneBlocks[0], displayName);
                        }
                        case "Calcite" -> {
                            add(ModInfo.calciteBlocks[0], displayName);
                        }
                        case "Clay" -> {
                            add(ModInfo.clayBlocks[0], displayName);
                        }
                        case "Coal" -> {
                            add(ModInfo.coalBlocks[0], displayName);
                        }
                        case "Cobblestone" -> {
                            add(ModInfo.cobbleBlocks[0], displayName);
                        }
                        case "Cobbled Deepslate" -> {
                            add(ModInfo.deepslateCobbleBlocks[0],displayName);
                        }
                        case "Diamond" -> {
                            add(ModInfo.diamondBlocks[0], displayName);
                        }
                        case "Diorite" -> {
                            add(ModInfo.dioriteBlocks[0], displayName);
                        }
                        case "Dirt" -> {
                            add(ModInfo.dirtBlocks[0], displayName);
                        }
                        case "Emerald" -> {
                            add(ModInfo.emeraldBlocks[0], displayName);
                        }
                        case "End Stone" -> {
                            add(ModInfo.endStoneBlocks[0], displayName);
                        }
                        case "Gold" -> {
                            add(ModInfo.goldBlocks[0], displayName);
                        }
                        case "Granite" -> {
                            add(ModInfo.graniteBlocks[0], displayName);
                        }
                        case "Gravel" -> {
                            add(ModInfo.gravelBlocks[0], displayName);
                        }
                        case "Iron" -> {
                            add(ModInfo.ironBlocks[0], displayName);
                        }
                        case "Lapis" -> {
                            add(ModInfo.lapisBlocks[0], displayName);
                        }
                        case "Netherrack" -> {
                            add(ModInfo.netherrackBlocks[0], displayName);
                        }
                        case "Quartz" -> {
                            add(ModInfo.quartzBlocks[0], displayName);
                        }
                        case "Redstone" -> {
                            add(ModInfo.redstoneBlocks[0], displayName);
                        }
                        case "Sand" -> {
                            add(ModInfo.sandBlocks[0], displayName);
                        }
                        case "Tuff" -> {
                            add(ModInfo.tuffBlocks[0], displayName);
                        }
                    }
                }
                else
                {
                    displayName = level.getDisplay() + " Compressed " + ores.getDisplay();
                    switch (ores.getDisplay())
                    {
                        case "Amethyst" -> {
                            add(ModInfo.amethystBlocks[level.getMetadata()], displayName);
                        }
                        case "Andesite" -> {
                            add(ModInfo.andesiteBlocks[level.getMetadata()], displayName);
                        }
                        case "Basalt" -> {
                            add(ModInfo.basaltBlocks[level.getMetadata()], displayName);
                        }
                        case "Blackstone" -> {
                            add(ModInfo.blackstoneBlocks[level.getMetadata()], displayName);
                        }
                        case "Calcite" -> {
                            add(ModInfo.calciteBlocks[level.getMetadata()], displayName);
                        }
                        case "Clay" -> {
                            add(ModInfo.clayBlocks[level.getMetadata()], displayName);
                        }
                        case "Coal" -> {
                            add(ModInfo.coalBlocks[level.getMetadata()], displayName);
                        }
                        case "Cobblestone" -> {
                            add(ModInfo.cobbleBlocks[level.getMetadata()], displayName);
                        }
                        case "Cobbled Deepslate" -> {
                            add(ModInfo.deepslateCobbleBlocks[level.getMetadata()],displayName);
                        }
                        case "Diamond" -> {
                            add(ModInfo.diamondBlocks[level.getMetadata()], displayName);
                        }
                        case "Diorite" -> {
                            add(ModInfo.dioriteBlocks[level.getMetadata()], displayName);
                        }
                        case "Dirt" -> {
                            add(ModInfo.dirtBlocks[level.getMetadata()], displayName);
                        }
                        case "Emerald" -> {
                            add(ModInfo.emeraldBlocks[level.getMetadata()], displayName);
                        }
                        case "End Stone" -> {
                            add(ModInfo.endStoneBlocks[level.getMetadata()], displayName);
                        }
                        case "Gold" -> {
                            add(ModInfo.goldBlocks[level.getMetadata()], displayName);
                        }
                        case "Granite" -> {
                            add(ModInfo.graniteBlocks[level.getMetadata()], displayName);
                        }
                        case "Gravel" -> {
                            add(ModInfo.gravelBlocks[level.getMetadata()], displayName);
                        }
                        case "Iron" -> {
                            add(ModInfo.ironBlocks[level.getMetadata()], displayName);
                        }
                        case "Lapis" -> {
                            add(ModInfo.lapisBlocks[level.getMetadata()], displayName);
                        }
                        case "Netherrack" -> {
                            add(ModInfo.netherrackBlocks[level.getMetadata()], displayName);
                        }
                        case "Quartz" -> {
                            add(ModInfo.quartzBlocks[level.getMetadata()], displayName);
                        }
                        case "Redstone" -> {
                            add(ModInfo.redstoneBlocks[level.getMetadata()], displayName);
                        }
                        case "Sand" -> {
                            add(ModInfo.sandBlocks[level.getMetadata()], displayName);
                        }
                        case "Tuff" -> {
                            add(ModInfo.tuffBlocks[level.getMetadata()], displayName);
                        }
                    }
                }
            }
        }
    }
    private void addAdvancementCreativeTab()
    {
        //Advancements
        createKey("compressedores.root","Compressed Ores","Start Collecting Resources");
        createKey("compressedores.craftcompressed","Small Step of the Journey","Craft a Compressed Block");
        createKey("compressedores.craftdouble","Double Down","Reach Compression Level 2");
        createKey("compressedores.crafttriple","Triple Threat","Reach Compression Level 3");
        createKey("compressedores.craftquadruple","Quad-Core","Reach Compression Level 4");
        createKey("compressedores.craftquintuple","Quintessential Quandary","Reach Compression Level 5");
        createKey("compressedores.craftsextuple","Six-Pack","Reach Compression Level 6");
        createKey("compressedores.craftseptuple","Seven Really Is the Luckiest Number","Reach Compression Level 7");
        createKey("compressedores.craftoctuple","Compression Master","Reach Top Compression Level");
        //Creative Tab
        add("itemgroup.compressedores","Compressed Ores");
    }
    private void createKey(String key,String name,String description)
    {
        String display = key + ".desc";
        add(key,name);
        add(display,description);
    }
}
