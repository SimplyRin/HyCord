package net.simplyrin.hyproxy.protocol;

import net.simplyrin.hyproxy.protocol.packets.connection.*;
import net.simplyrin.hyproxy.protocol.packets.auth.*;
import net.simplyrin.hyproxy.protocol.packets.setup.*;
import net.simplyrin.hyproxy.protocol.packets.assets.*;
import net.simplyrin.hyproxy.protocol.packets.player.*;
import net.simplyrin.hyproxy.protocol.packets.world.*;
import net.simplyrin.hyproxy.protocol.packets.entities.*;
import net.simplyrin.hyproxy.protocol.packets.inventory.*;
import net.simplyrin.hyproxy.protocol.packets.window.*;
import net.simplyrin.hyproxy.protocol.packets.interface_.*;
import net.simplyrin.hyproxy.protocol.packets.worldmap.*;
import net.simplyrin.hyproxy.protocol.packets.serveraccess.*;
import net.simplyrin.hyproxy.protocol.packets.machinima.*;
import net.simplyrin.hyproxy.protocol.packets.camera.*;
import net.simplyrin.hyproxy.protocol.packets.interaction.*;
import net.simplyrin.hyproxy.protocol.packets.asseteditor.*;
import net.simplyrin.hyproxy.protocol.packets.buildertools.*;

/**
 * Created by SimplyRin on 2026/01/14.
 *
 * Copyright (C) 2026 SimplyRin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
public class ProtocolRegistry {

    private static boolean initialized = false;

    public static synchronized void registerProtocols() {
        if (initialized) {
            return;
        }
        
        System.out.println("Hytale プロトコルパケットを登録中...");
        
        registerConnectionPackets();
        registerAuthPackets();
        registerSetupPackets();
        registerAssetsPackets();
        registerPlayerPackets();
        registerWorldPackets();
        registerEntitiesPackets();
        registerInventoryPackets();
        registerWindowPackets();
        registerInterfacePackets();
        registerWorldMapPackets();
        registerServerAccessPackets();
        registerMachinimaPackets();
        registerCameraPackets();
        registerInteractionPackets();
        registerAssetEditorPackets();
        registerBuilderToolsPackets();
        
        initialized = true;
        System.out.println("プロトコル登録完了: 267個のパケットを登録しました");
    }

    private static void registerConnectionPackets() {
        registerBidirectional(0, Connect.class);
        registerBidirectional(1, Disconnect.class);
        registerBidirectional(2, Ping.class);
        registerBidirectional(3, Pong.class);
    }

    private static void registerAuthPackets() {
        registerBidirectional(10, Status.class);
        registerBidirectional(11, AuthGrant.class);
        registerBidirectional(12, AuthToken.class);
        registerBidirectional(13, ServerAuthToken.class);
        registerBidirectional(14, ConnectAccept.class);
        registerBidirectional(15, PasswordResponse.class);
        registerBidirectional(16, PasswordAccepted.class);
        registerBidirectional(17, PasswordRejected.class);
        registerBidirectional(18, ClientReferral.class);
    }

    private static void registerSetupPackets() {
        registerBidirectional(20, WorldSettings.class);
        registerBidirectional(21, WorldLoadProgress.class);
        registerBidirectional(22, WorldLoadFinished.class);
        registerBidirectional(23, RequestAssets.class);
        registerBidirectional(24, AssetInitialize.class);
        registerBidirectional(25, AssetPart.class);
        registerBidirectional(26, AssetFinalize.class);
        registerBidirectional(27, RemoveAssets.class);
        registerBidirectional(28, RequestCommonAssetsRebuild.class);
        registerBidirectional(29, SetUpdateRate.class);
        registerBidirectional(30, SetTimeDilation.class);
        registerBidirectional(31, UpdateFeatures.class);
        registerBidirectional(32, ViewRadius.class);
        registerBidirectional(33, PlayerOptions.class);
        registerBidirectional(34, ServerTags.class);
    }

    private static void registerAssetsPackets() {
        registerBidirectional(40, UpdateBlockTypes.class);
        registerBidirectional(41, UpdateBlockHitboxes.class);
        registerBidirectional(42, UpdateBlockSoundSets.class);
        registerBidirectional(43, UpdateItemSoundSets.class);
        registerBidirectional(44, UpdateBlockParticleSets.class);
        registerBidirectional(45, UpdateBlockBreakingDecals.class);
        registerBidirectional(46, UpdateBlockSets.class);
        registerBidirectional(47, UpdateWeathers.class);
        registerBidirectional(48, UpdateTrails.class);
        registerBidirectional(49, UpdateParticleSystems.class);
        registerBidirectional(50, UpdateParticleSpawners.class);
        registerBidirectional(51, UpdateEntityEffects.class);
        registerBidirectional(52, UpdateItemPlayerAnimations.class);
        registerBidirectional(53, UpdateModelvfxs.class);
        registerBidirectional(54, UpdateItems.class);
        registerBidirectional(55, UpdateItemQualities.class);
        registerBidirectional(56, UpdateItemCategories.class);
        registerBidirectional(57, UpdateItemReticles.class);
        registerBidirectional(58, UpdateFieldcraftCategories.class);
        registerBidirectional(59, UpdateResourceTypes.class);
        registerBidirectional(60, UpdateRecipes.class);
        registerBidirectional(61, UpdateEnvironments.class);
        registerBidirectional(62, UpdateAmbienceFX.class);
        registerBidirectional(63, UpdateFluidFX.class);
        registerBidirectional(64, UpdateTranslations.class);
        registerBidirectional(65, UpdateSoundEvents.class);
        registerBidirectional(66, UpdateInteractions.class);
        registerBidirectional(67, UpdateRootInteractions.class);
        registerBidirectional(68, UpdateUnarmedInteractions.class);
        registerBidirectional(69, TrackOrUpdateObjective.class);
        registerBidirectional(70, UntrackObjective.class);
        registerBidirectional(71, UpdateObjectiveTask.class);
        registerBidirectional(72, UpdateEntityStatTypes.class);
        registerBidirectional(73, UpdateEntityUIComponents.class);
        registerBidirectional(74, UpdateHitboxCollisionConfig.class);
        registerBidirectional(75, UpdateRepulsionConfig.class);
        registerBidirectional(76, UpdateViewBobbing.class);
        registerBidirectional(77, UpdateCameraShake.class);
        registerBidirectional(78, UpdateBlockGroups.class);
        registerBidirectional(79, UpdateSoundSets.class);
        registerBidirectional(80, UpdateAudioCategories.class);
        registerBidirectional(81, UpdateReverbEffects.class);
        registerBidirectional(82, UpdateEqualizerEffects.class);
        registerBidirectional(83, UpdateFluids.class);
        registerBidirectional(84, UpdateTagPatterns.class);
        registerBidirectional(85, UpdateProjectileConfigs.class);
    }

    private static void registerPlayerPackets() {
        registerBidirectional(100, SetClientId.class);
        registerBidirectional(101, SetGameMode.class);
        registerBidirectional(102, SetMovementStates.class);
        registerBidirectional(103, SetBlockPlacementOverride.class);
        registerBidirectional(104, JoinWorld.class);
        registerBidirectional(105, ClientReady.class);
        registerBidirectional(106, LoadHotbar.class);
        registerBidirectional(107, SaveHotbar.class);
        registerBidirectional(108, ClientMovement.class);
        registerBidirectional(109, ClientTeleport.class);
        registerBidirectional(110, UpdateMovementSettings.class);
        registerBidirectional(111, MouseInteraction.class);
        registerBidirectional(112, DamageInfo.class);
        registerBidirectional(113, ReticleEvent.class);
        registerBidirectional(114, DisplayDebug.class);
        registerBidirectional(115, ClearDebugShapes.class);
        registerBidirectional(116, SyncPlayerPreferences.class);
        registerBidirectional(117, ClientPlaceBlock.class);
        registerBidirectional(118, UpdateMemoriesFeatureStatus.class);
        registerBidirectional(119, RemoveMapMarker.class);
    }

    private static void registerWorldPackets() {
        registerBidirectional(131, SetChunk.class);
        registerBidirectional(132, SetChunkHeightmap.class);
        registerBidirectional(133, SetChunkTintmap.class);
        registerBidirectional(134, SetChunkEnvironments.class);
        registerBidirectional(135, UnloadChunk.class);
        registerBidirectional(136, SetFluids.class);
        registerBidirectional(140, ServerSetBlock.class);
        registerBidirectional(141, ServerSetBlocks.class);
        registerBidirectional(142, ServerSetFluid.class);
        registerBidirectional(143, ServerSetFluids.class);
        registerBidirectional(144, UpdateBlockDamage.class);
        registerBidirectional(145, UpdateTimeSettings.class);
        registerBidirectional(146, UpdateTime.class);
        registerBidirectional(147, UpdateEditorTimeOverride.class);
        registerBidirectional(148, ClearEditorTimeOverride.class);
        registerBidirectional(149, UpdateWeather.class);
        registerBidirectional(150, UpdateEditorWeatherOverride.class);
        registerBidirectional(151, UpdateEnvironmentMusic.class);
        registerBidirectional(152, SpawnParticleSystem.class);
        registerBidirectional(153, SpawnBlockParticleSystem.class);
        registerBidirectional(154, PlaySoundEvent2D.class);
        registerBidirectional(155, PlaySoundEvent3D.class);
        registerBidirectional(156, PlaySoundEventEntity.class);
        registerBidirectional(157, UpdateSleepState.class);
        registerBidirectional(158, SetPaused.class);
        registerBidirectional(159, ServerSetPaused.class);
        registerBidirectional(360, UpdateSunSettings.class);
        registerBidirectional(361, UpdatePostFxSettings.class);
    }

    private static void registerEntitiesPackets() {
        registerBidirectional(160, SetEntitySeed.class);
        registerBidirectional(161, EntityUpdates.class);
        registerBidirectional(162, PlayAnimation.class);
        registerBidirectional(163, ChangeVelocity.class);
        registerBidirectional(164, ApplyKnockback.class);
        registerBidirectional(165, SpawnModelParticles.class);
        registerBidirectional(166, MountMovement.class);
    }

    private static void registerInventoryPackets() {
        registerBidirectional(170, UpdatePlayerInventory.class);
        registerBidirectional(171, SetCreativeItem.class);
        registerBidirectional(172, DropCreativeItem.class);
        registerBidirectional(173, SmartGiveCreativeItem.class);
        registerBidirectional(174, DropItemStack.class);
        registerBidirectional(175, MoveItemStack.class);
        registerBidirectional(176, SmartMoveItemStack.class);
        registerBidirectional(177, SetActiveSlot.class);
        registerBidirectional(178, SwitchHotbarBlockSet.class);
        registerBidirectional(179, InventoryAction.class);
    }

    private static void registerWindowPackets() {
        registerBidirectional(200, OpenWindow.class);
        registerBidirectional(201, UpdateWindow.class);
        registerBidirectional(202, CloseWindow.class);
        registerBidirectional(203, SendWindowAction.class);
        registerBidirectional(204, ClientOpenWindow.class);
    }

    private static void registerInterfacePackets() {
        registerBidirectional(210, ServerMessage.class);
        registerBidirectional(211, ChatMessage.class);
        registerBidirectional(212, Notification.class);
        registerBidirectional(213, KillFeedMessage.class);
        registerBidirectional(214, ShowEventTitle.class);
        registerBidirectional(215, HideEventTitle.class);
        registerBidirectional(216, SetPage.class);
        registerBidirectional(217, CustomHud.class);
        registerBidirectional(218, CustomPage.class);
        registerBidirectional(219, CustomPageEvent.class);
        registerBidirectional(222, EditorBlocksChange.class);
        registerBidirectional(223, ServerInfo.class);
        registerBidirectional(224, AddToServerPlayerList.class);
        registerBidirectional(225, RemoveFromServerPlayerList.class);
        registerBidirectional(226, UpdateServerPlayerList.class);
        registerBidirectional(227, UpdateServerPlayerListPing.class);
        registerBidirectional(228, UpdateKnownRecipes.class);
        registerBidirectional(229, UpdatePortal.class);
        registerBidirectional(230, UpdateVisibleHudComponents.class);
        registerBidirectional(231, ResetUserInterfaceState.class);
        registerBidirectional(232, UpdateLanguage.class);
        registerBidirectional(233, WorldSavingStatus.class);
        registerBidirectional(234, OpenChatWithCommand.class);
    }

    private static void registerWorldMapPackets() {
        registerBidirectional(240, UpdateWorldMapSettings.class);
        registerBidirectional(241, UpdateWorldMap.class);
        registerBidirectional(242, ClearWorldMap.class);
        registerBidirectional(243, UpdateWorldMapVisible.class);
        registerBidirectional(244, TeleportToWorldMapMarker.class);
        registerBidirectional(245, TeleportToWorldMapPosition.class);
    }

    private static void registerServerAccessPackets() {
        registerBidirectional(250, RequestServerAccess.class);
        registerBidirectional(251, UpdateServerAccess.class);
        registerBidirectional(252, SetServerAccess.class);
    }

    private static void registerMachinimaPackets() {
        registerBidirectional(260, RequestMachinimaActorModel.class);
        registerBidirectional(261, SetMachinimaActorModel.class);
        registerBidirectional(262, UpdateMachinimaScene.class);
    }

    private static void registerCameraPackets() {
        registerBidirectional(280, SetServerCamera.class);
        registerBidirectional(281, CameraShakeEffect.class);
        registerBidirectional(282, RequestFlyCameraMode.class);
        registerBidirectional(283, SetFlyCameraMode.class);
    }

    private static void registerInteractionPackets() {
        registerBidirectional(290, SyncInteractionChains.class);
        registerBidirectional(291, CancelInteractionChain.class);
        registerBidirectional(292, PlayInteractionFor.class);
        registerBidirectional(293, MountNPC.class);
        registerBidirectional(294, DismountNPC.class);
    }

    private static void registerAssetEditorPackets() {
        registerBidirectional(300, FailureReply.class);
        registerBidirectional(301, SuccessReply.class);
        registerBidirectional(302, AssetEditorInitialize.class);
        registerBidirectional(303, AssetEditorAuthorization.class);
        registerBidirectional(304, AssetEditorCapabilities.class);
        registerBidirectional(305, AssetEditorSetupSchemas.class);
        registerBidirectional(306, AssetEditorSetupAssetTypes.class);
        registerBidirectional(307, AssetEditorCreateDirectory.class);
        registerBidirectional(308, AssetEditorDeleteDirectory.class);
        registerBidirectional(309, AssetEditorRenameDirectory.class);
        registerBidirectional(310, AssetEditorFetchAsset.class);
        registerBidirectional(311, AssetEditorFetchJsonAssetWithParents.class);
        registerBidirectional(312, AssetEditorFetchAssetReply.class);
        registerBidirectional(313, AssetEditorFetchJsonAssetWithParentsReply.class);
        registerBidirectional(314, AssetEditorAssetPackSetup.class);
        registerBidirectional(315, AssetEditorUpdateAssetPack.class);
        registerBidirectional(316, AssetEditorCreateAssetPack.class);
        registerBidirectional(317, AssetEditorDeleteAssetPack.class);
        registerBidirectional(318, AssetEditorEnableAssetPack.class);
        registerBidirectional(319, AssetEditorAssetListSetup.class);
        registerBidirectional(320, AssetEditorAssetListUpdate.class);
        registerBidirectional(321, AssetEditorRequestChildrenList.class);
        registerBidirectional(322, AssetEditorRequestChildrenListReply.class);
        registerBidirectional(323, AssetEditorUpdateJsonAsset.class);
        registerBidirectional(324, AssetEditorUpdateAsset.class);
        registerBidirectional(325, AssetEditorJsonAssetUpdated.class);
        registerBidirectional(326, AssetEditorAssetUpdated.class);
        registerBidirectional(327, AssetEditorCreateAsset.class);
        registerBidirectional(328, AssetEditorRenameAsset.class);
        registerBidirectional(329, AssetEditorDeleteAsset.class);
        registerBidirectional(330, AssetEditorDiscardChanges.class);
        registerBidirectional(331, AssetEditorFetchAutoCompleteData.class);
        registerBidirectional(332, AssetEditorFetchAutoCompleteDataReply.class);
        registerBidirectional(333, AssetEditorRequestDataset.class);
        registerBidirectional(334, AssetEditorRequestDatasetReply.class);
        registerBidirectional(335, AssetEditorActivateButton.class);
        registerBidirectional(336, AssetEditorSelectAsset.class);
        registerBidirectional(337, AssetEditorPopupNotification.class);
        registerBidirectional(338, AssetEditorFetchLastModifiedAssets.class);
        registerBidirectional(339, AssetEditorLastModifiedAssets.class);
        registerBidirectional(340, AssetEditorModifiedAssetsCount.class);
        registerBidirectional(341, AssetEditorSubscribeModifiedAssetsChanges.class);
        registerBidirectional(342, AssetEditorExportAssets.class);
        registerBidirectional(343, AssetEditorExportAssetInitialize.class);
        registerBidirectional(344, AssetEditorExportAssetPart.class);
        registerBidirectional(345, AssetEditorExportAssetFinalize.class);
        registerBidirectional(346, AssetEditorExportDeleteAssets.class);
        registerBidirectional(347, AssetEditorExportComplete.class);
        registerBidirectional(348, AssetEditorRebuildCaches.class);
        registerBidirectional(349, AssetEditorUndoChanges.class);
        registerBidirectional(350, AssetEditorRedoChanges.class);
        registerBidirectional(351, AssetEditorUndoRedoReply.class);
        registerBidirectional(352, AssetEditorSetGameTime.class);
        registerBidirectional(353, AssetEditorUpdateSecondsPerGameDay.class);
        registerBidirectional(354, AssetEditorUpdateWeatherPreviewLock.class);
        registerBidirectional(355, AssetEditorUpdateModelPreview.class);
    }

    private static void registerBuilderToolsPackets() {
        // BuilderTools (400-423)
        registerBidirectional(400, BuilderToolArgUpdate.class);
        registerBidirectional(401, BuilderToolEntityAction.class);
        registerBidirectional(402, BuilderToolSetEntityTransform.class);
        registerBidirectional(403, BuilderToolExtrudeAction.class);
        registerBidirectional(404, BuilderToolStackArea.class);
        registerBidirectional(405, BuilderToolSelectionTransform.class);
        registerBidirectional(406, BuilderToolRotateClipboard.class);
        registerBidirectional(407, BuilderToolPasteClipboard.class);
        registerBidirectional(408, BuilderToolSetTransformationModeState.class);
        registerBidirectional(409, BuilderToolSelectionUpdate.class);
        registerBidirectional(410, BuilderToolSelectionToolAskForClipboard.class);
        registerBidirectional(411, BuilderToolSelectionToolReplyWithClipboard.class);
        registerBidirectional(412, BuilderToolGeneralAction.class);
        registerBidirectional(413, BuilderToolOnUseInteraction.class);
        registerBidirectional(414, BuilderToolLineAction.class);
        registerBidirectional(415, BuilderToolShowAnchor.class);
        registerBidirectional(416, BuilderToolHideAnchors.class);
        registerBidirectional(417, PrefabUnselectPrefab.class);
        registerBidirectional(418, BuilderToolsSetSoundSet.class);
        registerBidirectional(419, BuilderToolLaserPointer.class);
        registerBidirectional(420, BuilderToolSetEntityScale.class);
        registerBidirectional(421, BuilderToolSetEntityPickupEnabled.class);
        registerBidirectional(422, BuilderToolSetEntityLight.class);
        registerBidirectional(423, BuilderToolSetNPCDebug.class);
    }

    private static <T extends DefinedPacket> void registerBidirectional(int id, Class<T> packetClass) {
        Protocol.GAME.registerPacket(
            Protocol.Direction.TO_CLIENT,
            id,
            packetClass,
            () -> {
                try {
                    return packetClass.getDeclaredConstructor().newInstance();
                } catch (Exception e) {
                    throw new RuntimeException("Failed to create packet instance: " + packetClass.getName(), e);
                }
            }
        );
        
        Protocol.GAME.registerPacket(
            Protocol.Direction.TO_SERVER,
            id,
            packetClass,
            () -> {
                try {
                    return packetClass.getDeclaredConstructor().newInstance();
                } catch (Exception e) {
                    throw new RuntimeException("Failed to create packet instance: " + packetClass.getName(), e);
                }
            }
        );
    }

    static {
        registerProtocols();
    }
}

