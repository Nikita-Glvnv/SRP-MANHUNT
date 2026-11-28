crafting.shapedBuilder()
    .output(item('minecraft:rabbit_hide'))
    .shape([
    [item('srparasites:assimilated_flesh'), item('srparasites:assimilated_flesh'), null],
    [item('srparasites:assimilated_flesh'), item('srparasites:assimilated_flesh'), null],
    [null, null, null]
])
    .register()
	
crafting.shapedBuilder()
    .output(item('minecraft:leather'))
    .shape([
    [item('srparasites:assimilated_flesh'), item('srparasites:assimilated_flesh'), null],
    [item('srparasites:assimilated_flesh'), item('srparasites:assimilated_flesh'), null],
    [null, null, null]
])
    .register()

crafting.shapedBuilder()
    .output(item('minecraft:emerald'))
    .shape([
    [item('srparasites:beckon_drop'), item('srparasites:beckon_drop'), null],
    [item('srparasites:beckon_drop'), item('srparasites:beckon_drop'), null],
    [null, null, null]
])
    .register()

crafting.shapedBuilder()
    .output(item('srparasites:armor_helm'))
    .shape([
    [item('srparasites:vile_shell'), item('srparasites:living_core'), item('srparasites:vile_shell')],
    [item('srparasites:vile_shell'), null, item('srparasites:vile_shell')],
    [null, null, null]
])
    .register()

crafting.shapedBuilder()
    .output(item('srparasites:armor_chest'))
    .shape([
    [item('srparasites:vile_shell'), null, item('srparasites:vile_shell')],
    [item('srparasites:vile_shell'), item('srparasites:living_core'), item('srparasites:vile_shell')],
    [item('srparasites:vile_shell'),item('srparasites:vile_shell'), item('srparasites:vile_shell')]
])
    .register()

crafting.shapedBuilder()
    .output(item('srparasites:armor_pants'))
    .shape([
    [item('srparasites:vile_shell'), item('srparasites:living_core'), item('srparasites:vile_shell')],
    [item('srparasites:vile_shell'), null, item('srparasites:vile_shell')],
    [item('srparasites:vile_shell'), null, item('srparasites:vile_shell')]
])
    .register()
	
crafting.shapedBuilder()
    .output(item('srparasites:armor_boots'))
    .shape([
    [null, item('srparasites:living_core'), null],
    [item('srparasites:dispatcher_drop'), null, item('srparasites:dispatcher_drop')],
    [item('srparasites:vile_shell'), null, item('srparasites:vile_shell')]
])
    .register()

crafting.shapedBuilder()
    .output(item('srparasites:armor_helm_sentient'))
    .shape([
    [item('nocubessrparmory:dreadnaughtcore'),item('srpcotesia:vigilant_bone'), item('nocubessrparmory:dreadnaughtcore')],
    [item('nocubessrparmory:dreadnaughtcore'), item('srparasites:armor_helm'), item('nocubessrparmory:dreadnaughtcore')],
    [null, null, null]
])
    .register()

crafting.shapedBuilder()
    .output(item('srparasites:armor_chest_sentient'))
    .shape([
    [item('nocubessrparmory:overlordcore'), item('srparasites:armor_chest'), item('nocubessrparmory:overlordcore')],
    [item('nocubessrparmory:overlordcore'), item('srpcotesia:vigilant_bone'), item('nocubessrparmory:overlordcore')],
    [item('nocubessrparmory:overlordcore'), item('nocubessrparmory:overlordcore'), item('nocubessrparmory:overlordcore')]
])
    .register()

crafting.shapedBuilder()
    .output(item('srparasites:armor_pants_sentient'))
    .shape([
    [item('nocubessrparmory:dreadnaughtcore'), item('srpcotesia:vigilant_bone'), item('nocubessrparmory:dreadnaughtcore')],
    [item('nocubessrparmory:dreadnaughtcore'), item('srparasites:armor_pants'), item('nocubessrparmory:dreadnaughtcore')],
    [item('nocubessrparmory:dreadnaughtcore'), null, item('nocubessrparmory:dreadnaughtcore')]
])
    .register()
	
crafting.shapedBuilder()
    .output(item('srparasites:armor_boots_sentient'))
    .shape([
    [null, item('srpcotesia:vigilant_bone'), null],
    [item('srparasites:dispatcher_drop'), item('srparasites:armor_boots'), item('srparasites:dispatcher_drop')],
    [item('nocubessrparmory:dreadnaughtcore'), null, item('nocubessrparmory:dreadnaughtcore')]
])
    .register()
	
crafting.shapedBuilder()
    .output(item('srparasites:evolutionlure', 6))
    .shape([
    [null, item('srparasites:biomeheart'), null],
    [item('srparasites:itemthrow'), item('minecraft:nether_star'), item('srparasites:itemthrow')],
    [null, item('srparasites:colonyheart'), null]
])
    .register()


// Added from origincompass.json
crafting.shapedBuilder()
    .output(item('srparasites:origincompass'))
    .shape([
    [null, item('srparasites:lurecomponent6'), null],
    [item('srparasites:assimilated_flesh'), item('minecraft:compass'), item('srparasites:assimilated_flesh')],
    [null, item('srparasites:assimilated_flesh'), null]
])
    .register()

// Added from bloody_bone.json
crafting.shapedBuilder()
    .output(item('srparasites:bloody_bone'))
    .shape([
    [null, item('srparasites:hijacked_drop'), null],
    [item('srparasites:hijacked_drop'), item('minecraft:bone'), item('srparasites:hijacked_drop')],
    [null, item('srparasites:hijacked_drop'), null]
])
    .register()

// Added from bloody_iron_ingot.json
crafting.shapedBuilder()
    .output(item('srparasites:bloody_iron_ingot'))
    .shape([
    [null, item('srparasites:hijacked_drop'), null],
    [item('srparasites:hijacked_drop'), item('minecraft:iron_ingot'), item('srparasites:hijacked_drop')],
    [null, item('srparasites:hijacked_drop'), null]
])
    .register()

// Added from bloody_rod.json
crafting.shapedBuilder()
    .output(item('srparasites:bloody_rod'))
    .shape([
    [null, item('srparasites:hijacked_drop'), null],
    [item('srparasites:hijacked_drop'), item('minecraft:blaze_rod'), item('srparasites:hijacked_drop')],
    [null, item('srparasites:hijacked_drop'), null]
])
    .register()

// Added from colonycompas.json
crafting.shapedBuilder()
    .output(item('srparasites:colonycompass'))
    .shape([
    [null, item('srparasites:colonyheart'), null],
    [item('srparasites:assimilated_flesh'), item('minecraft:compass'), item('srparasites:assimilated_flesh')],
    [null, item('srparasites:assimilated_flesh'), null]
])
    .register()

// Added from nodecompass.json
crafting.shapedBuilder()
    .output(item('srparasites:nodecompass'))
    .shape([
    [null, item('srparasites:biomeheart'), null],
    [item('srparasites:assimilated_flesh'), item('minecraft:compass'), item('srparasites:assimilated_flesh')],
    [null, item('srparasites:assimilated_flesh'), null]
])
    .register()
