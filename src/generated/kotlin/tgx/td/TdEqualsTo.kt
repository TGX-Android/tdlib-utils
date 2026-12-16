/*
 * This file is a part of tdlib-utils
 * Copyright © 2014 (tgx-android@pm.me)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

@file:MadeByGenerator("GenerateTdlibFunctionsTask")
@file:JvmName("Td")
@file:JvmMultifileClass

package tgx.td

import me.vkryl.annotation.MadeByGenerator
import org.drinkless.tdlib.TdApi.*
import kotlin.contracts.ExperimentalContracts

fun AccentColor?.equalsTo(other: AccentColor?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    AccentColor(
      this.id,
      this.builtInAccentColorId,
      this.lightThemeColors,
      this.darkThemeColors,
      this.minChannelChatBoostLevel
    )
  }
  this.id == b.id &&
  this.builtInAccentColorId == b.builtInAccentColorId &&
  this.minChannelChatBoostLevel == b.minChannelChatBoostLevel &&
  this.lightThemeColors.contentEqualsOrEmpty(b.lightThemeColors) &&
  this.darkThemeColors.contentEqualsOrEmpty(b.darkThemeColors)
}

fun AccountInfo?.equalsTo(other: AccountInfo?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    AccountInfo(
      this.registrationMonth,
      this.registrationYear,
      this.phoneNumberCountryCode,
      this.lastNameChangeDate,
      this.lastPhotoChangeDate
    )
  }
  this.registrationMonth == b.registrationMonth &&
  this.registrationYear == b.registrationYear &&
  this.lastNameChangeDate == b.lastNameChangeDate &&
  this.lastPhotoChangeDate == b.lastPhotoChangeDate &&
  this.phoneNumberCountryCode.equalsOrEmpty(b.phoneNumberCountryCode)
}

fun AnimatedChatPhoto?.equalsTo(other: AnimatedChatPhoto?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    AnimatedChatPhoto(
      this.length,
      this.file,
      this.mainFrameTimestamp
    )
  }
  this.length == b.length &&
  this.mainFrameTimestamp == b.mainFrameTimestamp &&
  this.file.equalsTo(b.file)
}

fun Animation?.equalsTo(other: Animation?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Animation(
      this.duration,
      this.width,
      this.height,
      this.fileName,
      this.mimeType,
      this.hasStickers,
      this.minithumbnail,
      this.thumbnail,
      this.animation
    )
  }
  this.duration == b.duration &&
  this.width == b.width &&
  this.height == b.height &&
  this.hasStickers == b.hasStickers &&
  this.fileName.equalsOrEmpty(b.fileName) &&
  this.mimeType.equalsOrEmpty(b.mimeType) &&
  this.minithumbnail.equalsTo(b.minithumbnail) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.animation.equalsTo(b.animation)
}

fun Audio?.equalsTo(other: Audio?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Audio(
      this.duration,
      this.title,
      this.performer,
      this.fileName,
      this.mimeType,
      this.albumCoverMinithumbnail,
      this.albumCoverThumbnail,
      this.externalAlbumCovers,
      this.audio
    )
  }
  this.duration == b.duration &&
  this.title.equalsOrEmpty(b.title) &&
  this.performer.equalsOrEmpty(b.performer) &&
  this.fileName.equalsOrEmpty(b.fileName) &&
  this.mimeType.equalsOrEmpty(b.mimeType) &&
  this.albumCoverMinithumbnail.equalsTo(b.albumCoverMinithumbnail) &&
  this.albumCoverThumbnail.equalsTo(b.albumCoverThumbnail) &&
  this.externalAlbumCovers.equalsTo(b.externalAlbumCovers) &&
  this.audio.equalsTo(b.audio)
}

fun Background?.equalsTo(other: Background?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Background(
      this.id,
      this.isDefault,
      this.isDark,
      this.name,
      this.document,
      this.type
    )
  }
  this.id == b.id &&
  this.isDefault == b.isDefault &&
  this.isDark == b.isDark &&
  this.name.equalsOrEmpty(b.name) &&
  this.document.equalsTo(b.document) &&
  this.type.equalsTo(b.type)
}

fun Call?.equalsTo(other: Call?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Call(
      this.id,
      this.uniqueId,
      this.userId,
      this.isOutgoing,
      this.isVideo,
      this.state
    )
  }
  this.id == b.id &&
  this.uniqueId == b.uniqueId &&
  this.userId == b.userId &&
  this.isOutgoing == b.isOutgoing &&
  this.isVideo == b.isVideo &&
  this.state.equalsTo(b.state)
}

fun CallProtocol?.equalsTo(other: CallProtocol?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    CallProtocol(
      this.udpP2p,
      this.udpReflector,
      this.minLayer,
      this.maxLayer,
      this.libraryVersions
    )
  }
  this.udpP2p == b.udpP2p &&
  this.udpReflector == b.udpReflector &&
  this.minLayer == b.minLayer &&
  this.maxLayer == b.maxLayer &&
  this.libraryVersions.contentEqualsOrEmpty(b.libraryVersions)
}

fun CallServer?.equalsTo(other: CallServer?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    CallServer(
      this.id,
      this.ipAddress,
      this.ipv6Address,
      this.port,
      this.type
    )
  }
  this.id == b.id &&
  this.port == b.port &&
  this.ipAddress.equalsOrEmpty(b.ipAddress) &&
  this.ipv6Address.equalsOrEmpty(b.ipv6Address) &&
  this.type.equalsTo(b.type)
}

fun Array<CallServer>?.equalsTo(other: Array<CallServer>?): Boolean = 
  this.contentEqualsOrEmpty(other, CallServer::equalsTo)
fun ChatAdministratorRights?.equalsTo(other: ChatAdministratorRights?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ChatAdministratorRights(
      this.canManageChat,
      this.canChangeInfo,
      this.canPostMessages,
      this.canEditMessages,
      this.canDeleteMessages,
      this.canInviteUsers,
      this.canRestrictMembers,
      this.canPinMessages,
      this.canManageTopics,
      this.canPromoteMembers,
      this.canManageVideoChats,
      this.canPostStories,
      this.canEditStories,
      this.canDeleteStories,
      this.canManageDirectMessages,
      this.canManageTags,
      this.canSendWelcomeMessages,
      this.isAnonymous
    )
  }
  this.canManageChat == b.canManageChat &&
  this.canChangeInfo == b.canChangeInfo &&
  this.canPostMessages == b.canPostMessages &&
  this.canEditMessages == b.canEditMessages &&
  this.canDeleteMessages == b.canDeleteMessages &&
  this.canInviteUsers == b.canInviteUsers &&
  this.canRestrictMembers == b.canRestrictMembers &&
  this.canPinMessages == b.canPinMessages &&
  this.canManageTopics == b.canManageTopics &&
  this.canPromoteMembers == b.canPromoteMembers &&
  this.canManageVideoChats == b.canManageVideoChats &&
  this.canPostStories == b.canPostStories &&
  this.canEditStories == b.canEditStories &&
  this.canDeleteStories == b.canDeleteStories &&
  this.canManageDirectMessages == b.canManageDirectMessages &&
  this.canManageTags == b.canManageTags &&
  this.canSendWelcomeMessages == b.canSendWelcomeMessages &&
  this.isAnonymous == b.isAnonymous
}

fun ChatFolderIcon?.equalsTo(other: ChatFolderIcon?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ChatFolderIcon(
      this.name
    )
  }
  this.name.equalsOrEmpty(b.name)
}

@OptIn(ExperimentalContracts::class)
fun ChatFolderName?.equalsTo(other: ChatFolderName?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ChatFolderName(
      this.text,
      this.animateCustomEmoji
    )
  }
  this.animateCustomEmoji == b.animateCustomEmoji &&
  this.text.equalsTo(b.text)
}

fun ChatPermissions?.equalsTo(other: ChatPermissions?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ChatPermissions(
      this.canSendBasicMessages,
      this.canSendAudios,
      this.canSendDocuments,
      this.canSendPhotos,
      this.canSendVideos,
      this.canSendVideoNotes,
      this.canSendVoiceNotes,
      this.canSendPolls,
      this.canSendOtherMessages,
      this.canAddLinkPreviews,
      this.canReactToMessages,
      this.canEditTag,
      this.canChangeInfo,
      this.canInviteUsers,
      this.canPinMessages,
      this.canCreateTopics
    )
  }
  this.canSendBasicMessages == b.canSendBasicMessages &&
  this.canSendAudios == b.canSendAudios &&
  this.canSendDocuments == b.canSendDocuments &&
  this.canSendPhotos == b.canSendPhotos &&
  this.canSendVideos == b.canSendVideos &&
  this.canSendVideoNotes == b.canSendVideoNotes &&
  this.canSendVoiceNotes == b.canSendVoiceNotes &&
  this.canSendPolls == b.canSendPolls &&
  this.canSendOtherMessages == b.canSendOtherMessages &&
  this.canAddLinkPreviews == b.canAddLinkPreviews &&
  this.canReactToMessages == b.canReactToMessages &&
  this.canEditTag == b.canEditTag &&
  this.canChangeInfo == b.canChangeInfo &&
  this.canInviteUsers == b.canInviteUsers &&
  this.canPinMessages == b.canPinMessages &&
  this.canCreateTopics == b.canCreateTopics
}

fun ChatPhoto?.equalsTo(other: ChatPhoto?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ChatPhoto(
      this.id,
      this.addedDate,
      this.minithumbnail,
      this.sizes,
      this.animation,
      this.smallAnimation,
      this.sticker
    )
  }
  this.id == b.id &&
  this.addedDate == b.addedDate &&
  this.minithumbnail.equalsTo(b.minithumbnail) &&
  this.sizes.equalsTo(b.sizes) &&
  this.animation.equalsTo(b.animation) &&
  this.smallAnimation.equalsTo(b.smallAnimation) &&
  this.sticker.equalsTo(b.sticker)
}

fun ChatPhotoInfo?.equalsTo(other: ChatPhotoInfo?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ChatPhotoInfo(
      this.small,
      this.big,
      this.minithumbnail,
      this.hasAnimation,
      this.isPersonal
    )
  }
  this.hasAnimation == b.hasAnimation &&
  this.isPersonal == b.isPersonal &&
  this.small.equalsTo(b.small) &&
  this.big.equalsTo(b.big) &&
  this.minithumbnail.equalsTo(b.minithumbnail)
}

fun ChatPhotoSticker?.equalsTo(other: ChatPhotoSticker?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ChatPhotoSticker(
      this.type,
      this.backgroundFill
    )
  }
  this.type.equalsTo(b.type) &&
  this.backgroundFill.equalsTo(b.backgroundFill)
}

fun ClosedVectorPath?.equalsTo(other: ClosedVectorPath?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ClosedVectorPath(
      this.commands
    )
  }
  this.commands.equalsTo(b.commands)
}

fun Array<ClosedVectorPath>?.equalsTo(other: Array<ClosedVectorPath>?): Boolean = 
  this.contentEqualsOrEmpty(other, ClosedVectorPath::equalsTo)
fun Contact?.equalsTo(other: Contact?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Contact(
      this.phoneNumber,
      this.firstName,
      this.lastName,
      this.vcard,
      this.userId
    )
  }
  this.userId == b.userId &&
  this.phoneNumber.equalsOrEmpty(b.phoneNumber) &&
  this.firstName.equalsOrEmpty(b.firstName) &&
  this.lastName.equalsOrEmpty(b.lastName) &&
  this.vcard.equalsOrEmpty(b.vcard)
}

fun Document?.equalsTo(other: Document?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Document(
      this.fileName,
      this.mimeType,
      this.minithumbnail,
      this.thumbnail,
      this.document
    )
  }
  this.fileName.equalsOrEmpty(b.fileName) &&
  this.mimeType.equalsOrEmpty(b.mimeType) &&
  this.minithumbnail.equalsTo(b.minithumbnail) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.document.equalsTo(b.document)
}

fun Array<Document>?.equalsTo(other: Array<Document>?): Boolean = 
  this.contentEqualsOrEmpty(other, Document::equalsTo)
fun Error?.equalsTo(other: Error?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Error(
      this.code,
      this.message
    )
  }
  this.code == b.code &&
  this.message.equalsOrEmpty(b.message)
}

fun Gift?.equalsTo(other: Gift?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Gift(
      this.id,
      this.publisherChatId,
      this.sticker,
      this.starCount,
      this.defaultSellStarCount,
      this.upgradeStarCount,
      this.upgradeVariantCount,
      this.hasColors,
      this.isForBirthday,
      this.isPremium,
      this.isNew,
      this.auctionInfo,
      this.nextSendDate,
      this.userLimits,
      this.overallLimits,
      this.background,
      this.firstSendDate,
      this.lastSendDate
    )
  }
  this.id == b.id &&
  this.publisherChatId == b.publisherChatId &&
  this.starCount == b.starCount &&
  this.defaultSellStarCount == b.defaultSellStarCount &&
  this.upgradeStarCount == b.upgradeStarCount &&
  this.upgradeVariantCount == b.upgradeVariantCount &&
  this.hasColors == b.hasColors &&
  this.isForBirthday == b.isForBirthday &&
  this.isPremium == b.isPremium &&
  this.isNew == b.isNew &&
  this.nextSendDate == b.nextSendDate &&
  this.firstSendDate == b.firstSendDate &&
  this.lastSendDate == b.lastSendDate &&
  this.sticker.equalsTo(b.sticker) &&
  this.auctionInfo.equalsTo(b.auctionInfo) &&
  this.userLimits.equalsTo(b.userLimits) &&
  this.overallLimits.equalsTo(b.overallLimits) &&
  this.background.equalsTo(b.background)
}

fun GiftAuction?.equalsTo(other: GiftAuction?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GiftAuction(
      this.id,
      this.giftsPerRound,
      this.startDate
    )
  }
  this.giftsPerRound == b.giftsPerRound &&
  this.startDate == b.startDate &&
  this.id.equalsOrEmpty(b.id)
}

fun GiftBackground?.equalsTo(other: GiftBackground?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GiftBackground(
      this.centerColor,
      this.edgeColor,
      this.textColor
    )
  }
  this.centerColor == b.centerColor &&
  this.edgeColor == b.edgeColor &&
  this.textColor == b.textColor
}

fun GiftPurchaseLimits?.equalsTo(other: GiftPurchaseLimits?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GiftPurchaseLimits(
      this.totalCount,
      this.remainingCount
    )
  }
  this.totalCount == b.totalCount &&
  this.remainingCount == b.remainingCount
}

fun GiftResaleParameters?.equalsTo(other: GiftResaleParameters?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GiftResaleParameters(
      this.starCount,
      this.gramCentCount,
      this.gramAmount,
      this.gramOnly,
      this.isFixedOnChain,
      this.canBeManaged
    )
  }
  this.starCount == b.starCount &&
  this.gramCentCount == b.gramCentCount &&
  this.gramAmount == b.gramAmount &&
  this.gramOnly == b.gramOnly &&
  this.isFixedOnChain == b.isFixedOnChain &&
  this.canBeManaged == b.canBeManaged
}

fun GroupCall?.equalsTo(other: GroupCall?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GroupCall(
      this.id,
      this.uniqueId,
      this.title,
      this.inviteLink,
      this.paidMessageStarCount,
      this.scheduledStartDate,
      this.enabledStartNotification,
      this.isActive,
      this.isVideoChat,
      this.isLiveStory,
      this.isRtmpStream,
      this.isJoined,
      this.needRejoin,
      this.isOwned,
      this.canBeManaged,
      this.participantCount,
      this.hasHiddenListeners,
      this.loadedAllParticipants,
      this.messageSenderId,
      this.recentSpeakers,
      this.isMyVideoEnabled,
      this.isMyVideoPaused,
      this.canEnableVideo,
      this.muteNewParticipants,
      this.canToggleMuteNewParticipants,
      this.canSendMessages,
      this.areMessagesAllowed,
      this.canToggleAreMessagesAllowed,
      this.canDeleteMessages,
      this.recordDuration,
      this.isVideoRecorded,
      this.duration
    )
  }
  this.id == b.id &&
  this.uniqueId == b.uniqueId &&
  this.paidMessageStarCount == b.paidMessageStarCount &&
  this.scheduledStartDate == b.scheduledStartDate &&
  this.enabledStartNotification == b.enabledStartNotification &&
  this.isActive == b.isActive &&
  this.isVideoChat == b.isVideoChat &&
  this.isLiveStory == b.isLiveStory &&
  this.isRtmpStream == b.isRtmpStream &&
  this.isJoined == b.isJoined &&
  this.needRejoin == b.needRejoin &&
  this.isOwned == b.isOwned &&
  this.canBeManaged == b.canBeManaged &&
  this.participantCount == b.participantCount &&
  this.hasHiddenListeners == b.hasHiddenListeners &&
  this.loadedAllParticipants == b.loadedAllParticipants &&
  this.isMyVideoEnabled == b.isMyVideoEnabled &&
  this.isMyVideoPaused == b.isMyVideoPaused &&
  this.canEnableVideo == b.canEnableVideo &&
  this.muteNewParticipants == b.muteNewParticipants &&
  this.canToggleMuteNewParticipants == b.canToggleMuteNewParticipants &&
  this.canSendMessages == b.canSendMessages &&
  this.areMessagesAllowed == b.areMessagesAllowed &&
  this.canToggleAreMessagesAllowed == b.canToggleAreMessagesAllowed &&
  this.canDeleteMessages == b.canDeleteMessages &&
  this.recordDuration == b.recordDuration &&
  this.isVideoRecorded == b.isVideoRecorded &&
  this.duration == b.duration &&
  this.title.equalsOrEmpty(b.title) &&
  this.inviteLink.equalsOrEmpty(b.inviteLink) &&
  this.messageSenderId.equalsTo(b.messageSenderId) &&
  this.recentSpeakers.equalsTo(b.recentSpeakers)
}

fun GroupCallParticipant?.equalsTo(other: GroupCallParticipant?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GroupCallParticipant(
      this.participantId,
      this.audioSourceId,
      this.screenSharingAudioSourceId,
      this.videoInfo,
      this.screenSharingVideoInfo,
      this.bio,
      this.isCurrentUser,
      this.isSpeaking,
      this.isHandRaised,
      this.canBeMutedForAllUsers,
      this.canBeUnmutedForAllUsers,
      this.canBeMutedForCurrentUser,
      this.canBeUnmutedForCurrentUser,
      this.isMutedForAllUsers,
      this.isMutedForCurrentUser,
      this.canUnmuteSelf,
      this.volumeLevel,
      this.order
    )
  }
  this.audioSourceId == b.audioSourceId &&
  this.screenSharingAudioSourceId == b.screenSharingAudioSourceId &&
  this.isCurrentUser == b.isCurrentUser &&
  this.isSpeaking == b.isSpeaking &&
  this.isHandRaised == b.isHandRaised &&
  this.canBeMutedForAllUsers == b.canBeMutedForAllUsers &&
  this.canBeUnmutedForAllUsers == b.canBeUnmutedForAllUsers &&
  this.canBeMutedForCurrentUser == b.canBeMutedForCurrentUser &&
  this.canBeUnmutedForCurrentUser == b.canBeUnmutedForCurrentUser &&
  this.isMutedForAllUsers == b.isMutedForAllUsers &&
  this.isMutedForCurrentUser == b.isMutedForCurrentUser &&
  this.canUnmuteSelf == b.canUnmuteSelf &&
  this.volumeLevel == b.volumeLevel &&
  this.participantId.equalsTo(b.participantId) &&
  this.videoInfo.equalsTo(b.videoInfo) &&
  this.screenSharingVideoInfo.equalsTo(b.screenSharingVideoInfo) &&
  this.bio.equalsOrEmpty(b.bio) &&
  this.order.equalsOrEmpty(b.order)
}

fun GroupCallParticipantVideoInfo?.equalsTo(other: GroupCallParticipantVideoInfo?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GroupCallParticipantVideoInfo(
      this.sourceGroups,
      this.endpointId,
      this.isPaused
    )
  }
  this.isPaused == b.isPaused &&
  this.sourceGroups.equalsTo(b.sourceGroups) &&
  this.endpointId.equalsOrEmpty(b.endpointId)
}

fun GroupCallRecentSpeaker?.equalsTo(other: GroupCallRecentSpeaker?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GroupCallRecentSpeaker(
      this.participantId,
      this.isSpeaking
    )
  }
  this.isSpeaking == b.isSpeaking &&
  this.participantId.equalsTo(b.participantId)
}

fun Array<GroupCallRecentSpeaker>?.equalsTo(other: Array<GroupCallRecentSpeaker>?): Boolean = 
  this.contentEqualsOrEmpty(other, GroupCallRecentSpeaker::equalsTo)
fun GroupCallVideoSourceGroup?.equalsTo(other: GroupCallVideoSourceGroup?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    GroupCallVideoSourceGroup(
      this.semantics,
      this.sourceIds
    )
  }
  this.semantics.equalsOrEmpty(b.semantics) &&
  this.sourceIds.contentEqualsOrEmpty(b.sourceIds)
}

fun Array<GroupCallVideoSourceGroup>?.equalsTo(other: Array<GroupCallVideoSourceGroup>?): Boolean = 
  this.contentEqualsOrEmpty(other, GroupCallVideoSourceGroup::equalsTo)
fun InlineButton?.equalsTo(other: InlineButton?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InlineButton(
      this.text,
      this.style,
      this.type
    )
  }
  this.text.equalsTo(b.text) &&
  this.style.equalsTo(b.style) &&
  this.type.equalsTo(b.type)
}

fun Array<InlineButton>?.equalsTo(other: Array<InlineButton>?): Boolean = 
  this.contentEqualsOrEmpty(other, InlineButton::equalsTo)
fun Array<Array<InlineButton>>?.equalsTo(other: Array<Array<InlineButton>>?): Boolean = 
  this.contentEqualsOrEmpty(other, Array<InlineButton>::equalsTo)
fun InlineKeyboardButton?.equalsTo(other: InlineKeyboardButton?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InlineKeyboardButton(
      this.text,
      this.iconCustomEmojiId,
      this.style,
      this.type
    )
  }
  this.iconCustomEmojiId == b.iconCustomEmojiId &&
  this.text.equalsOrEmpty(b.text) &&
  this.style.equalsTo(b.style) &&
  this.type.equalsTo(b.type)
}

fun Array<InlineKeyboardButton>?.equalsTo(other: Array<InlineKeyboardButton>?): Boolean = 
  this.contentEqualsOrEmpty(other, InlineKeyboardButton::equalsTo)
fun Array<Array<InlineKeyboardButton>>?.equalsTo(other: Array<Array<InlineKeyboardButton>>?): Boolean = 
  this.contentEqualsOrEmpty(other, Array<InlineKeyboardButton>::equalsTo)
fun InputAnimation?.equalsTo(other: InputAnimation?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputAnimation(
      this.animation,
      this.thumbnail,
      this.addedStickerFileIds,
      this.duration,
      this.width,
      this.height
    )
  }
  this.duration == b.duration &&
  this.width == b.width &&
  this.height == b.height &&
  this.animation.equalsTo(b.animation) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.addedStickerFileIds.contentEqualsOrEmpty(b.addedStickerFileIds)
}

fun InputAudio?.equalsTo(other: InputAudio?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputAudio(
      this.audio,
      this.albumCoverThumbnail,
      this.duration,
      this.title,
      this.performer
    )
  }
  this.duration == b.duration &&
  this.audio.equalsTo(b.audio) &&
  this.albumCoverThumbnail.equalsTo(b.albumCoverThumbnail) &&
  this.title.equalsOrEmpty(b.title) &&
  this.performer.equalsOrEmpty(b.performer)
}

@OptIn(ExperimentalContracts::class)
fun InputChecklist?.equalsTo(other: InputChecklist?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputChecklist(
      this.title,
      this.tasks,
      this.othersCanAddTasks,
      this.othersCanMarkTasksAsDone
    )
  }
  this.othersCanAddTasks == b.othersCanAddTasks &&
  this.othersCanMarkTasksAsDone == b.othersCanMarkTasksAsDone &&
  this.title.equalsTo(b.title) &&
  this.tasks.equalsTo(b.tasks)
}

@OptIn(ExperimentalContracts::class)
fun InputChecklistTask?.equalsTo(other: InputChecklistTask?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputChecklistTask(
      this.id,
      this.text
    )
  }
  this.id == b.id &&
  this.text.equalsTo(b.text)
}

fun Array<InputChecklistTask>?.equalsTo(other: Array<InputChecklistTask>?): Boolean = 
  this.contentEqualsOrEmpty(other, InputChecklistTask::equalsTo)
fun InputDocument?.equalsTo(other: InputDocument?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputDocument(
      this.document,
      this.thumbnail,
      this.disableContentTypeDetection
    )
  }
  this.disableContentTypeDetection == b.disableContentTypeDetection &&
  this.document.equalsTo(b.document) &&
  this.thumbnail.equalsTo(b.thumbnail)
}

@OptIn(ExperimentalContracts::class)
fun InputMessagePaidMedia?.equalsTo(other: InputMessagePaidMedia?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputMessagePaidMedia(
      this.starCount,
      this.paidMedia,
      this.caption,
      this.showCaptionAboveMedia,
      this.payload
    )
  }
  this.starCount == b.starCount &&
  this.showCaptionAboveMedia == b.showCaptionAboveMedia &&
  this.paidMedia.equalsTo(b.paidMedia) &&
  this.caption.equalsTo(b.caption) &&
  this.payload.equalsOrEmpty(b.payload)
}

fun Array<InputMessagePaidMedia>?.equalsTo(other: Array<InputMessagePaidMedia>?): Boolean = 
  this.contentEqualsOrEmpty(other, InputMessagePaidMedia::equalsTo)
fun InputPageBlockListItem?.equalsTo(other: InputPageBlockListItem?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputPageBlockListItem(
      this.blocks,
      this.hasCheckbox,
      this.isChecked,
      this.value,
      this.type
    )
  }
  this.hasCheckbox == b.hasCheckbox &&
  this.isChecked == b.isChecked &&
  this.value == b.value &&
  this.blocks.equalsTo(b.blocks) &&
  this.type.equalsOrEmpty(b.type)
}

fun Array<InputPageBlockListItem>?.equalsTo(other: Array<InputPageBlockListItem>?): Boolean = 
  this.contentEqualsOrEmpty(other, InputPageBlockListItem::equalsTo)
fun InputPaidMedia?.equalsTo(other: InputPaidMedia?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputPaidMedia(
      this.type,
      this.media,
      this.thumbnail,
      this.addedStickerFileIds,
      this.width,
      this.height
    )
  }
  this.width == b.width &&
  this.height == b.height &&
  this.type.equalsTo(b.type) &&
  this.media.equalsTo(b.media) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.addedStickerFileIds.contentEqualsOrEmpty(b.addedStickerFileIds)
}

fun Array<InputPaidMedia>?.equalsTo(other: Array<InputPaidMedia>?): Boolean = 
  this.contentEqualsOrEmpty(other, InputPaidMedia::equalsTo)
fun InputPhoto?.equalsTo(other: InputPhoto?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputPhoto(
      this.photo,
      this.thumbnail,
      this.video,
      this.addedStickerFileIds,
      this.width,
      this.height
    )
  }
  this.width == b.width &&
  this.height == b.height &&
  this.photo.equalsTo(b.photo) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.video.equalsTo(b.video) &&
  this.addedStickerFileIds.contentEqualsOrEmpty(b.addedStickerFileIds)
}

@OptIn(ExperimentalContracts::class)
fun InputPollOption?.equalsTo(other: InputPollOption?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputPollOption(
      this.text,
      this.media
    )
  }
  this.text.equalsTo(b.text) &&
  this.media.equalsTo(b.media)
}

fun Array<InputPollOption>?.equalsTo(other: Array<InputPollOption>?): Boolean = 
  this.contentEqualsOrEmpty(other, InputPollOption::equalsTo)
fun InputRichMessage?.equalsTo(other: InputRichMessage?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputRichMessage(
      this.source,
      this.isRtl,
      this.detectAutomaticBlocks
    )
  }
  this.isRtl == b.isRtl &&
  this.detectAutomaticBlocks == b.detectAutomaticBlocks &&
  this.source.equalsTo(b.source)
}

fun InputRichMessageMedia?.equalsTo(other: InputRichMessageMedia?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputRichMessageMedia(
      this.id,
      this.media
    )
  }
  this.id.equalsOrEmpty(b.id) &&
  this.media.equalsTo(b.media)
}

fun Array<InputRichMessageMedia>?.equalsTo(other: Array<InputRichMessageMedia>?): Boolean = 
  this.contentEqualsOrEmpty(other, InputRichMessageMedia::equalsTo)
fun InputSticker?.equalsTo(other: InputSticker?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputSticker(
      this.sticker,
      this.thumbnail,
      this.width,
      this.height
    )
  }
  this.width == b.width &&
  this.height == b.height &&
  this.sticker.equalsTo(b.sticker) &&
  this.thumbnail.equalsTo(b.thumbnail)
}

fun InputThumbnail?.equalsTo(other: InputThumbnail?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputThumbnail(
      this.thumbnail,
      this.width,
      this.height
    )
  }
  this.width == b.width &&
  this.height == b.height &&
  this.thumbnail.equalsTo(b.thumbnail)
}

fun InputVideo?.equalsTo(other: InputVideo?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputVideo(
      this.video,
      this.thumbnail,
      this.cover,
      this.startTimestamp,
      this.addedStickerFileIds,
      this.duration,
      this.width,
      this.height,
      this.supportsStreaming
    )
  }
  this.startTimestamp == b.startTimestamp &&
  this.duration == b.duration &&
  this.width == b.width &&
  this.height == b.height &&
  this.supportsStreaming == b.supportsStreaming &&
  this.video.equalsTo(b.video) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.cover.equalsTo(b.cover) &&
  this.addedStickerFileIds.contentEqualsOrEmpty(b.addedStickerFileIds)
}

fun InputVideoNote?.equalsTo(other: InputVideoNote?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputVideoNote(
      this.videoNote,
      this.thumbnail,
      this.duration,
      this.length
    )
  }
  this.duration == b.duration &&
  this.length == b.length &&
  this.videoNote.equalsTo(b.videoNote) &&
  this.thumbnail.equalsTo(b.thumbnail)
}

fun InputVoiceNote?.equalsTo(other: InputVoiceNote?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    InputVoiceNote(
      this.voiceNote,
      this.duration,
      this.waveform
    )
  }
  this.duration == b.duration &&
  this.voiceNote.equalsTo(b.voiceNote) &&
  this.waveform.contentEqualsOrEmpty(b.waveform)
}

fun Invoice?.equalsTo(other: Invoice?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Invoice(
      this.currency,
      this.priceParts,
      this.subscriptionPeriod,
      this.maxTipAmount,
      this.suggestedTipAmounts,
      this.recurringPaymentTermsOfServiceUrl,
      this.termsOfServiceUrl,
      this.isTest,
      this.needName,
      this.needPhoneNumber,
      this.needEmailAddress,
      this.needShippingAddress,
      this.sendPhoneNumberToProvider,
      this.sendEmailAddressToProvider,
      this.isFlexible
    )
  }
  this.subscriptionPeriod == b.subscriptionPeriod &&
  this.maxTipAmount == b.maxTipAmount &&
  this.isTest == b.isTest &&
  this.needName == b.needName &&
  this.needPhoneNumber == b.needPhoneNumber &&
  this.needEmailAddress == b.needEmailAddress &&
  this.needShippingAddress == b.needShippingAddress &&
  this.sendPhoneNumberToProvider == b.sendPhoneNumberToProvider &&
  this.sendEmailAddressToProvider == b.sendEmailAddressToProvider &&
  this.isFlexible == b.isFlexible &&
  this.currency.equalsOrEmpty(b.currency) &&
  this.priceParts.equalsTo(b.priceParts) &&
  this.recurringPaymentTermsOfServiceUrl.equalsOrEmpty(b.recurringPaymentTermsOfServiceUrl) &&
  this.termsOfServiceUrl.equalsOrEmpty(b.termsOfServiceUrl) &&
  this.suggestedTipAmounts.contentEqualsOrEmpty(b.suggestedTipAmounts)
}

fun KeyboardButton?.equalsTo(other: KeyboardButton?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    KeyboardButton(
      this.text,
      this.iconCustomEmojiId,
      this.style,
      this.type
    )
  }
  this.iconCustomEmojiId == b.iconCustomEmojiId &&
  this.text.equalsOrEmpty(b.text) &&
  this.style.equalsTo(b.style) &&
  this.type.equalsTo(b.type)
}

fun Array<KeyboardButton>?.equalsTo(other: Array<KeyboardButton>?): Boolean = 
  this.contentEqualsOrEmpty(other, KeyboardButton::equalsTo)
fun Array<Array<KeyboardButton>>?.equalsTo(other: Array<Array<KeyboardButton>>?): Boolean = 
  this.contentEqualsOrEmpty(other, Array<KeyboardButton>::equalsTo)
fun LabeledPricePart?.equalsTo(other: LabeledPricePart?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    LabeledPricePart(
      this.label,
      this.amount
    )
  }
  this.amount == b.amount &&
  this.label.equalsOrEmpty(b.label)
}

fun Array<LabeledPricePart>?.equalsTo(other: Array<LabeledPricePart>?): Boolean = 
  this.contentEqualsOrEmpty(other, LabeledPricePart::equalsTo)
fun LiveLocation?.equalsTo(other: LiveLocation?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    LiveLocation(
      this.location,
      this.livePeriod,
      this.heading,
      this.proximityAlertRadius
    )
  }
  this.livePeriod == b.livePeriod &&
  this.heading == b.heading &&
  this.proximityAlertRadius == b.proximityAlertRadius &&
  this.location.equalsTo(b.location)
}

fun LocalFile?.equalsTo(other: LocalFile?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    LocalFile(
      this.path,
      this.canBeDownloaded,
      this.canBeDeleted,
      this.isDownloadingActive,
      this.isDownloadingCompleted,
      this.downloadOffset,
      this.downloadedPrefixSize,
      this.downloadedSize
    )
  }
  this.canBeDownloaded == b.canBeDownloaded &&
  this.canBeDeleted == b.canBeDeleted &&
  this.isDownloadingActive == b.isDownloadingActive &&
  this.isDownloadingCompleted == b.isDownloadingCompleted &&
  this.downloadOffset == b.downloadOffset &&
  this.downloadedPrefixSize == b.downloadedPrefixSize &&
  this.downloadedSize == b.downloadedSize &&
  this.path.equalsOrEmpty(b.path)
}

fun Location?.equalsTo(other: Location?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Location(
      this.latitude,
      this.longitude,
      this.horizontalAccuracy
    )
  }
  this.latitude == b.latitude &&
  this.longitude == b.longitude &&
  this.horizontalAccuracy == b.horizontalAccuracy
}

fun MaskPosition?.equalsTo(other: MaskPosition?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    MaskPosition(
      this.point,
      this.xShift,
      this.yShift,
      this.scale
    )
  }
  this.xShift == b.xShift &&
  this.yShift == b.yShift &&
  this.scale == b.scale &&
  this.point.equalsTo(b.point)
}

@OptIn(ExperimentalContracts::class)
fun MessageCopyOptions?.equalsTo(other: MessageCopyOptions?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    MessageCopyOptions(
      this.sendCopy,
      this.replaceCaption,
      this.newCaption,
      this.newShowCaptionAboveMedia
    )
  }
  this.sendCopy == b.sendCopy &&
  this.replaceCaption == b.replaceCaption &&
  this.newShowCaptionAboveMedia == b.newShowCaptionAboveMedia &&
  this.newCaption.equalsTo(b.newCaption)
}

fun MessageGroupCall?.equalsTo(other: MessageGroupCall?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    MessageGroupCall(
      this.uniqueId,
      this.isActive,
      this.wasMissed,
      this.isVideo,
      this.duration,
      this.otherParticipantIds
    )
  }
  this.uniqueId == b.uniqueId &&
  this.isActive == b.isActive &&
  this.wasMissed == b.wasMissed &&
  this.isVideo == b.isVideo &&
  this.duration == b.duration &&
  this.otherParticipantIds.equalsTo(b.otherParticipantIds)
}

fun MessageLocation?.equalsTo(other: MessageLocation?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    MessageLocation(
      this.location
    )
  }
  this.location.equalsTo(b.location)
}

fun PageBlockCaption?.equalsTo(other: PageBlockCaption?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    PageBlockCaption(
      this.text,
      this.credit
    )
  }
  this.text.equalsTo(b.text) &&
  this.credit.equalsTo(b.credit)
}

fun PageBlockListItem?.equalsTo(other: PageBlockListItem?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    PageBlockListItem(
      this.label,
      this.blocks,
      this.hasCheckbox,
      this.isChecked,
      this.value,
      this.type
    )
  }
  this.hasCheckbox == b.hasCheckbox &&
  this.isChecked == b.isChecked &&
  this.value == b.value &&
  this.label.equalsOrEmpty(b.label) &&
  this.blocks.equalsTo(b.blocks) &&
  this.type.equalsOrEmpty(b.type)
}

fun Array<PageBlockListItem>?.equalsTo(other: Array<PageBlockListItem>?): Boolean = 
  this.contentEqualsOrEmpty(other, PageBlockListItem::equalsTo)
fun PageBlockRelatedArticle?.equalsTo(other: PageBlockRelatedArticle?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    PageBlockRelatedArticle(
      this.url,
      this.title,
      this.description,
      this.photo,
      this.author,
      this.publishDate
    )
  }
  this.publishDate == b.publishDate &&
  this.url.equalsOrEmpty(b.url) &&
  this.title.equalsOrEmpty(b.title) &&
  this.description.equalsOrEmpty(b.description) &&
  this.photo.equalsTo(b.photo) &&
  this.author.equalsOrEmpty(b.author)
}

fun Array<PageBlockRelatedArticle>?.equalsTo(other: Array<PageBlockRelatedArticle>?): Boolean = 
  this.contentEqualsOrEmpty(other, PageBlockRelatedArticle::equalsTo)
fun PageBlockTableCell?.equalsTo(other: PageBlockTableCell?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    PageBlockTableCell(
      this.text,
      this.isHeader,
      this.colspan,
      this.rowspan,
      this.align,
      this.valign
    )
  }
  this.isHeader == b.isHeader &&
  this.colspan == b.colspan &&
  this.rowspan == b.rowspan &&
  this.text.equalsTo(b.text) &&
  this.align.equalsTo(b.align) &&
  this.valign.equalsTo(b.valign)
}

fun Array<PageBlockTableCell>?.equalsTo(other: Array<PageBlockTableCell>?): Boolean = 
  this.contentEqualsOrEmpty(other, PageBlockTableCell::equalsTo)
fun Array<Array<PageBlockTableCell>>?.equalsTo(other: Array<Array<PageBlockTableCell>>?): Boolean = 
  this.contentEqualsOrEmpty(other, Array<PageBlockTableCell>::equalsTo)
fun Photo?.equalsTo(other: Photo?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Photo(
      this.hasStickers,
      this.minithumbnail,
      this.sizes
    )
  }
  this.hasStickers == b.hasStickers &&
  this.minithumbnail.equalsTo(b.minithumbnail) &&
  this.sizes.equalsTo(b.sizes)
}

fun PhotoSize?.equalsTo(other: PhotoSize?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    PhotoSize(
      this.type,
      this.photo,
      this.width,
      this.height,
      this.progressiveSizes
    )
  }
  this.width == b.width &&
  this.height == b.height &&
  this.type.equalsOrEmpty(b.type) &&
  this.photo.equalsTo(b.photo) &&
  this.progressiveSizes.contentEqualsOrEmpty(b.progressiveSizes)
}

fun Point?.equalsTo(other: Point?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Point(
      this.x,
      this.y
    )
  }
  this.x == b.x &&
  this.y == b.y
}

fun ProfileAccentColor?.equalsTo(other: ProfileAccentColor?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ProfileAccentColor(
      this.id,
      this.lightThemeColors,
      this.darkThemeColors,
      this.minSupergroupChatBoostLevel,
      this.minChannelChatBoostLevel
    )
  }
  this.id == b.id &&
  this.minSupergroupChatBoostLevel == b.minSupergroupChatBoostLevel &&
  this.minChannelChatBoostLevel == b.minChannelChatBoostLevel &&
  this.lightThemeColors.equalsTo(b.lightThemeColors) &&
  this.darkThemeColors.equalsTo(b.darkThemeColors)
}

fun ProfileAccentColors?.equalsTo(other: ProfileAccentColors?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ProfileAccentColors(
      this.paletteColors,
      this.backgroundColors,
      this.storyColors
    )
  }
  this.paletteColors.contentEqualsOrEmpty(b.paletteColors) &&
  this.backgroundColors.contentEqualsOrEmpty(b.backgroundColors) &&
  this.storyColors.contentEqualsOrEmpty(b.storyColors)
}

fun Proxy?.equalsTo(other: Proxy?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Proxy(
      this.server,
      this.port,
      this.type
    )
  }
  this.port == b.port &&
  this.server.equalsOrEmpty(b.server) &&
  this.type.equalsTo(b.type)
}

fun RemoteFile?.equalsTo(other: RemoteFile?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    RemoteFile(
      this.id,
      this.uniqueId,
      this.isUploadingActive,
      this.isUploadingCompleted,
      this.uploadedSize
    )
  }
  this.isUploadingActive == b.isUploadingActive &&
  this.isUploadingCompleted == b.isUploadingCompleted &&
  this.uploadedSize == b.uploadedSize &&
  this.id.equalsOrEmpty(b.id) &&
  this.uniqueId.equalsOrEmpty(b.uniqueId)
}

fun RichMessage?.equalsTo(other: RichMessage?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    RichMessage(
      this.blocks,
      this.isRtl,
      this.isFull
    )
  }
  this.isRtl == b.isRtl &&
  this.isFull == b.isFull &&
  this.blocks.equalsTo(b.blocks)
}

fun Sticker?.equalsTo(other: Sticker?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Sticker(
      this.id,
      this.setId,
      this.width,
      this.height,
      this.emoji,
      this.format,
      this.fullType,
      this.thumbnail,
      this.sticker
    )
  }
  this.id == b.id &&
  this.setId == b.setId &&
  this.width == b.width &&
  this.height == b.height &&
  this.emoji.equalsOrEmpty(b.emoji) &&
  this.format.equalsTo(b.format) &&
  this.fullType.equalsTo(b.fullType) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.sticker.equalsTo(b.sticker)
}

fun Array<Sticker>?.equalsTo(other: Array<Sticker>?): Boolean = 
  this.contentEqualsOrEmpty(other, Sticker::equalsTo)
fun TargetChatTypes?.equalsTo(other: TargetChatTypes?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    TargetChatTypes(
      this.allowUserChats,
      this.allowBotChats,
      this.allowGroupChats,
      this.allowChannelChats
    )
  }
  this.allowUserChats == b.allowUserChats &&
  this.allowBotChats == b.allowBotChats &&
  this.allowGroupChats == b.allowGroupChats &&
  this.allowChannelChats == b.allowChannelChats
}

fun TextEntity?.equalsTo(other: TextEntity?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    TextEntity(
      this.offset,
      this.length,
      this.type
    )
  }
  this.offset == b.offset &&
  this.length == b.length &&
  this.type.equalsTo(b.type)
}

@OptIn(ExperimentalContracts::class)
fun TextQuote?.equalsTo(other: TextQuote?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    TextQuote(
      this.text,
      this.richTexts,
      this.position,
      this.isManual
    )
  }
  this.position == b.position &&
  this.isManual == b.isManual &&
  this.text.equalsTo(b.text) &&
  this.richTexts.equalsTo(b.richTexts)
}

fun ThemeSettings?.equalsTo(other: ThemeSettings?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    ThemeSettings(
      this.baseTheme,
      this.accentColor,
      this.background,
      this.outgoingMessageFill,
      this.animateOutgoingMessageFill,
      this.hasOutgoingMessageAccentColor,
      this.outgoingMessageAccentColor
    )
  }
  this.accentColor == b.accentColor &&
  this.animateOutgoingMessageFill == b.animateOutgoingMessageFill &&
  this.hasOutgoingMessageAccentColor == b.hasOutgoingMessageAccentColor &&
  this.outgoingMessageAccentColor == b.outgoingMessageAccentColor &&
  this.baseTheme.equalsTo(b.baseTheme) &&
  this.background.equalsTo(b.background) &&
  this.outgoingMessageFill.equalsTo(b.outgoingMessageFill)
}

fun Thumbnail?.equalsTo(other: Thumbnail?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Thumbnail(
      this.format,
      this.width,
      this.height,
      this.file
    )
  }
  this.width == b.width &&
  this.height == b.height &&
  this.format.equalsTo(b.format) &&
  this.file.equalsTo(b.file)
}

fun Array<Thumbnail>?.equalsTo(other: Array<Thumbnail>?): Boolean = 
  this.contentEqualsOrEmpty(other, Thumbnail::equalsTo)
fun TonConnectConnectRequest?.equalsTo(other: TonConnectConnectRequest?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    TonConnectConnectRequest(
      this.manifestUrl,
      this.items
    )
  }
  this.manifestUrl.equalsOrEmpty(b.manifestUrl) &&
  this.items.equalsTo(b.items)
}

@OptIn(ExperimentalContracts::class)
fun UpgradedGift?.equalsTo(other: UpgradedGift?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    UpgradedGift(
      this.id,
      this.regularGiftId,
      this.publisherChatId,
      this.title,
      this.name,
      this.number,
      this.totalUpgradedCount,
      this.maxUpgradedCount,
      this.isBurned,
      this.isCrafted,
      this.isPremium,
      this.isThemeAvailable,
      this.usedThemeChatId,
      this.hostId,
      this.ownerId,
      this.ownerAddress,
      this.ownerName,
      this.giftAddress,
      this.canBeTonWalletCardBackground,
      this.model,
      this.symbol,
      this.backdrop,
      this.originalDetails,
      this.colors,
      this.usesOnChainResale,
      this.resaleParameters,
      this.feeBasisPoints,
      this.canSendPurchaseOffer,
      this.minOnChainPurchaseOfferGramAmount,
      this.craftProbabilityPerMille,
      this.valueCurrency,
      this.valueAmount,
      this.valueUsdAmount
    )
  }
  this.id == b.id &&
  this.regularGiftId == b.regularGiftId &&
  this.publisherChatId == b.publisherChatId &&
  this.number == b.number &&
  this.totalUpgradedCount == b.totalUpgradedCount &&
  this.maxUpgradedCount == b.maxUpgradedCount &&
  this.isBurned == b.isBurned &&
  this.isCrafted == b.isCrafted &&
  this.isPremium == b.isPremium &&
  this.isThemeAvailable == b.isThemeAvailable &&
  this.usedThemeChatId == b.usedThemeChatId &&
  this.canBeTonWalletCardBackground == b.canBeTonWalletCardBackground &&
  this.usesOnChainResale == b.usesOnChainResale &&
  this.feeBasisPoints == b.feeBasisPoints &&
  this.canSendPurchaseOffer == b.canSendPurchaseOffer &&
  this.minOnChainPurchaseOfferGramAmount == b.minOnChainPurchaseOfferGramAmount &&
  this.craftProbabilityPerMille == b.craftProbabilityPerMille &&
  this.valueAmount == b.valueAmount &&
  this.valueUsdAmount == b.valueUsdAmount &&
  this.title.equalsOrEmpty(b.title) &&
  this.name.equalsOrEmpty(b.name) &&
  this.hostId.equalsTo(b.hostId) &&
  this.ownerId.equalsTo(b.ownerId) &&
  this.ownerAddress.equalsOrEmpty(b.ownerAddress) &&
  this.ownerName.equalsOrEmpty(b.ownerName) &&
  this.giftAddress.equalsOrEmpty(b.giftAddress) &&
  this.model.equalsTo(b.model) &&
  this.symbol.equalsTo(b.symbol) &&
  this.backdrop.equalsTo(b.backdrop) &&
  this.originalDetails.equalsTo(b.originalDetails) &&
  this.colors.equalsTo(b.colors) &&
  this.resaleParameters.equalsTo(b.resaleParameters) &&
  this.valueCurrency.equalsOrEmpty(b.valueCurrency)
}

fun UpgradedGiftBackdrop?.equalsTo(other: UpgradedGiftBackdrop?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    UpgradedGiftBackdrop(
      this.id,
      this.name,
      this.colors,
      this.rarity
    )
  }
  this.id == b.id &&
  this.name.equalsOrEmpty(b.name) &&
  this.colors.equalsTo(b.colors) &&
  this.rarity.equalsTo(b.rarity)
}

fun UpgradedGiftBackdropColors?.equalsTo(other: UpgradedGiftBackdropColors?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    UpgradedGiftBackdropColors(
      this.centerColor,
      this.edgeColor,
      this.symbolColor,
      this.textColor
    )
  }
  this.centerColor == b.centerColor &&
  this.edgeColor == b.edgeColor &&
  this.symbolColor == b.symbolColor &&
  this.textColor == b.textColor
}

fun UpgradedGiftColors?.equalsTo(other: UpgradedGiftColors?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    UpgradedGiftColors(
      this.id,
      this.modelCustomEmojiId,
      this.symbolCustomEmojiId,
      this.lightThemeAccentColor,
      this.lightThemeColors,
      this.darkThemeAccentColor,
      this.darkThemeColors
    )
  }
  this.id == b.id &&
  this.modelCustomEmojiId == b.modelCustomEmojiId &&
  this.symbolCustomEmojiId == b.symbolCustomEmojiId &&
  this.lightThemeAccentColor == b.lightThemeAccentColor &&
  this.darkThemeAccentColor == b.darkThemeAccentColor &&
  this.lightThemeColors.contentEqualsOrEmpty(b.lightThemeColors) &&
  this.darkThemeColors.contentEqualsOrEmpty(b.darkThemeColors)
}

fun UpgradedGiftModel?.equalsTo(other: UpgradedGiftModel?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    UpgradedGiftModel(
      this.name,
      this.sticker,
      this.rarity,
      this.isCrafted
    )
  }
  this.isCrafted == b.isCrafted &&
  this.name.equalsOrEmpty(b.name) &&
  this.sticker.equalsTo(b.sticker) &&
  this.rarity.equalsTo(b.rarity)
}

@OptIn(ExperimentalContracts::class)
fun UpgradedGiftOriginalDetails?.equalsTo(other: UpgradedGiftOriginalDetails?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    UpgradedGiftOriginalDetails(
      this.senderId,
      this.receiverId,
      this.text,
      this.date
    )
  }
  this.date == b.date &&
  this.senderId.equalsTo(b.senderId) &&
  this.receiverId.equalsTo(b.receiverId) &&
  this.text.equalsTo(b.text)
}

fun UpgradedGiftSymbol?.equalsTo(other: UpgradedGiftSymbol?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    UpgradedGiftSymbol(
      this.name,
      this.sticker,
      this.rarity
    )
  }
  this.name.equalsOrEmpty(b.name) &&
  this.sticker.equalsTo(b.sticker) &&
  this.rarity.equalsTo(b.rarity)
}

fun Usernames?.equalsTo(other: Usernames?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Usernames(
      this.activeUsernames,
      this.disabledUsernames,
      this.editableUsername,
      this.collectibleUsernames,
      this.secondaryUsername
    )
  }
  this.editableUsername.equalsOrEmpty(b.editableUsername) &&
  this.secondaryUsername.equalsOrEmpty(b.secondaryUsername) &&
  this.activeUsernames.contentEqualsOrEmpty(b.activeUsernames) &&
  this.disabledUsernames.contentEqualsOrEmpty(b.disabledUsernames) &&
  this.collectibleUsernames.contentEqualsOrEmpty(b.collectibleUsernames)
}

fun Venue?.equalsTo(other: Venue?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Venue(
      this.location,
      this.title,
      this.address,
      this.provider,
      this.id,
      this.type
    )
  }
  this.location.equalsTo(b.location) &&
  this.title.equalsOrEmpty(b.title) &&
  this.address.equalsOrEmpty(b.address) &&
  this.provider.equalsOrEmpty(b.provider) &&
  this.id.equalsOrEmpty(b.id) &&
  this.type.equalsOrEmpty(b.type)
}

fun Video?.equalsTo(other: Video?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    Video(
      this.duration,
      this.width,
      this.height,
      this.fileName,
      this.mimeType,
      this.hasStickers,
      this.supportsStreaming,
      this.minithumbnail,
      this.thumbnail,
      this.video
    )
  }
  this.duration == b.duration &&
  this.width == b.width &&
  this.height == b.height &&
  this.hasStickers == b.hasStickers &&
  this.supportsStreaming == b.supportsStreaming &&
  this.fileName.equalsOrEmpty(b.fileName) &&
  this.mimeType.equalsOrEmpty(b.mimeType) &&
  this.minithumbnail.equalsTo(b.minithumbnail) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.video.equalsTo(b.video)
}

fun VideoNote?.equalsTo(other: VideoNote?): Boolean = this.safeEqualsTo(other) { b ->
  if (COMPILE_CHECK) {
    VideoNote(
      this.duration,
      this.waveform,
      this.length,
      this.minithumbnail,
      this.thumbnail,
      this.speechRecognitionResult,
      this.video
    )
  }
  this.duration == b.duration &&
  this.length == b.length &&
  this.minithumbnail.equalsTo(b.minithumbnail) &&
  this.thumbnail.equalsTo(b.thumbnail) &&
  this.speechRecognitionResult.equalsTo(b.speechRecognitionResult) &&
  this.video.equalsTo(b.video) &&
  this.waveform.contentEqualsOrEmpty(b.waveform)
}

fun BackgroundFill?.equalsTo(other: BackgroundFill?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    BackgroundFillFreeformGradient.CONSTRUCTOR -> {
      require(this is BackgroundFillFreeformGradient && b is BackgroundFillFreeformGradient)
      if (COMPILE_CHECK) {
        BackgroundFillFreeformGradient(
          this.colors
        )
      }
      this.colors.contentEqualsOrEmpty(b.colors)
    }
    BackgroundFillGradient.CONSTRUCTOR -> {
      require(this is BackgroundFillGradient && b is BackgroundFillGradient)
      if (COMPILE_CHECK) {
        BackgroundFillGradient(
          this.topColor,
          this.bottomColor,
          this.rotationAngle
        )
      }
      this.topColor == b.topColor &&
      this.bottomColor == b.bottomColor &&
      this.rotationAngle == b.rotationAngle
    }
    BackgroundFillSolid.CONSTRUCTOR -> {
      require(this is BackgroundFillSolid && b is BackgroundFillSolid)
      if (COMPILE_CHECK) {
        BackgroundFillSolid(
          this.color
        )
      }
      this.color == b.color
    }
    else -> {
      assertBackgroundFill_6086fe10()
      throw unsupported(this)
    }
  }
}

fun BuiltInTheme?.equalsTo(other: BuiltInTheme?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    BuiltInThemeArctic.CONSTRUCTOR,
    BuiltInThemeClassic.CONSTRUCTOR,
    BuiltInThemeDay.CONSTRUCTOR,
    BuiltInThemeNight.CONSTRUCTOR,
    BuiltInThemeTinted.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertBuiltInTheme_3dd5c5d2()
      throw unsupported(this)
    }
  }
}

fun ButtonStyle?.equalsTo(other: ButtonStyle?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    ButtonStyleDanger.CONSTRUCTOR,
    ButtonStyleDefault.CONSTRUCTOR,
    ButtonStyleLink.CONSTRUCTOR,
    ButtonStylePrimary.CONSTRUCTOR,
    ButtonStyleSuccess.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertButtonStyle_4f30e8d0()
      throw unsupported(this)
    }
  }
}

fun CallDiscardReason?.equalsTo(other: CallDiscardReason?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    CallDiscardReasonDeclined.CONSTRUCTOR,
    CallDiscardReasonDisconnected.CONSTRUCTOR,
    CallDiscardReasonEmpty.CONSTRUCTOR,
    CallDiscardReasonHungUp.CONSTRUCTOR,
    CallDiscardReasonMissed.CONSTRUCTOR ->
      true // nothing to compare
    CallDiscardReasonUpgradeToGroupCall.CONSTRUCTOR -> {
      require(this is CallDiscardReasonUpgradeToGroupCall && b is CallDiscardReasonUpgradeToGroupCall)
      if (COMPILE_CHECK) {
        CallDiscardReasonUpgradeToGroupCall(
          this.inviteLink
        )
      }
      this.inviteLink.equalsOrEmpty(b.inviteLink)
    }
    else -> {
      assertCallDiscardReason_241d03d4()
      throw unsupported(this)
    }
  }
}

fun CallServerType?.equalsTo(other: CallServerType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    CallServerTypeTelegramReflector.CONSTRUCTOR -> {
      require(this is CallServerTypeTelegramReflector && b is CallServerTypeTelegramReflector)
      if (COMPILE_CHECK) {
        CallServerTypeTelegramReflector(
          this.peerTag,
          this.isTcp
        )
      }
      this.isTcp == b.isTcp &&
      this.peerTag.contentEqualsOrEmpty(b.peerTag)
    }
    CallServerTypeWebrtc.CONSTRUCTOR -> {
      require(this is CallServerTypeWebrtc && b is CallServerTypeWebrtc)
      if (COMPILE_CHECK) {
        CallServerTypeWebrtc(
          this.username,
          this.password,
          this.supportsTurn,
          this.supportsStun
        )
      }
      this.supportsTurn == b.supportsTurn &&
      this.supportsStun == b.supportsStun &&
      this.username.equalsOrEmpty(b.username) &&
      this.password.equalsOrEmpty(b.password)
    }
    else -> {
      assertCallServerType_569fa9f7()
      throw unsupported(this)
    }
  }
}

fun CallState?.equalsTo(other: CallState?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    CallStateExchangingKeys.CONSTRUCTOR,
    CallStateHangingUp.CONSTRUCTOR ->
      true // nothing to compare
    CallStateDiscarded.CONSTRUCTOR -> {
      require(this is CallStateDiscarded && b is CallStateDiscarded)
      if (COMPILE_CHECK) {
        CallStateDiscarded(
          this.reason,
          this.needRating,
          this.needDebugInformation,
          this.needLog
        )
      }
      this.needRating == b.needRating &&
      this.needDebugInformation == b.needDebugInformation &&
      this.needLog == b.needLog &&
      this.reason.equalsTo(b.reason)
    }
    CallStateError.CONSTRUCTOR -> {
      require(this is CallStateError && b is CallStateError)
      if (COMPILE_CHECK) {
        CallStateError(
          this.error
        )
      }
      this.error.equalsTo(b.error)
    }
    CallStatePending.CONSTRUCTOR -> {
      require(this is CallStatePending && b is CallStatePending)
      if (COMPILE_CHECK) {
        CallStatePending(
          this.isCreated,
          this.isReceived
        )
      }
      this.isCreated == b.isCreated &&
      this.isReceived == b.isReceived
    }
    CallStateReady.CONSTRUCTOR -> {
      require(this is CallStateReady && b is CallStateReady)
      if (COMPILE_CHECK) {
        CallStateReady(
          this.protocol,
          this.servers,
          this.config,
          this.encryptionKey,
          this.emojis,
          this.allowP2p,
          this.isGroupCallSupported,
          this.customParameters
        )
      }
      this.allowP2p == b.allowP2p &&
      this.isGroupCallSupported == b.isGroupCallSupported &&
      this.protocol.equalsTo(b.protocol) &&
      this.servers.equalsTo(b.servers) &&
      this.config.equalsOrEmpty(b.config) &&
      this.customParameters.equalsOrEmpty(b.customParameters) &&
      this.encryptionKey.contentEqualsOrEmpty(b.encryptionKey) &&
      this.emojis.contentEqualsOrEmpty(b.emojis)
    }
    else -> {
      assertCallState_2604589b()
      throw unsupported(this)
    }
  }
}

fun CanSendMessageToUserResult?.equalsTo(other: CanSendMessageToUserResult?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    CanSendMessageToUserResultOk.CONSTRUCTOR,
    CanSendMessageToUserResultUserIsDeleted.CONSTRUCTOR,
    CanSendMessageToUserResultUserRestrictsNewChats.CONSTRUCTOR ->
      true // nothing to compare
    CanSendMessageToUserResultUserHasPaidMessages.CONSTRUCTOR -> {
      require(this is CanSendMessageToUserResultUserHasPaidMessages && b is CanSendMessageToUserResultUserHasPaidMessages)
      if (COMPILE_CHECK) {
        CanSendMessageToUserResultUserHasPaidMessages(
          this.outgoingPaidMessageStarCount
        )
      }
      this.outgoingPaidMessageStarCount == b.outgoingPaidMessageStarCount
    }
    else -> {
      assertCanSendMessageToUserResult_15fb1d0f()
      throw unsupported(this)
    }
  }
}

fun ChatAction?.equalsTo(other: ChatAction?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ChatActionCancel.CONSTRUCTOR,
    ChatActionChoosingContact.CONSTRUCTOR,
    ChatActionChoosingLocation.CONSTRUCTOR,
    ChatActionChoosingSticker.CONSTRUCTOR,
    ChatActionRecordingVideo.CONSTRUCTOR,
    ChatActionRecordingVideoNote.CONSTRUCTOR,
    ChatActionRecordingVoiceNote.CONSTRUCTOR,
    ChatActionStartPlayingGame.CONSTRUCTOR,
    ChatActionTyping.CONSTRUCTOR ->
      true // nothing to compare
    ChatActionUploadingDocument.CONSTRUCTOR -> {
      require(this is ChatActionUploadingDocument && b is ChatActionUploadingDocument)
      if (COMPILE_CHECK) {
        ChatActionUploadingDocument(
          this.progress
        )
      }
      this.progress == b.progress
    }
    ChatActionUploadingPhoto.CONSTRUCTOR -> {
      require(this is ChatActionUploadingPhoto && b is ChatActionUploadingPhoto)
      if (COMPILE_CHECK) {
        ChatActionUploadingPhoto(
          this.progress
        )
      }
      this.progress == b.progress
    }
    ChatActionUploadingVideo.CONSTRUCTOR -> {
      require(this is ChatActionUploadingVideo && b is ChatActionUploadingVideo)
      if (COMPILE_CHECK) {
        ChatActionUploadingVideo(
          this.progress
        )
      }
      this.progress == b.progress
    }
    ChatActionUploadingVideoNote.CONSTRUCTOR -> {
      require(this is ChatActionUploadingVideoNote && b is ChatActionUploadingVideoNote)
      if (COMPILE_CHECK) {
        ChatActionUploadingVideoNote(
          this.progress
        )
      }
      this.progress == b.progress
    }
    ChatActionUploadingVoiceNote.CONSTRUCTOR -> {
      require(this is ChatActionUploadingVoiceNote && b is ChatActionUploadingVoiceNote)
      if (COMPILE_CHECK) {
        ChatActionUploadingVoiceNote(
          this.progress
        )
      }
      this.progress == b.progress
    }
    ChatActionWatchingAnimations.CONSTRUCTOR -> {
      require(this is ChatActionWatchingAnimations && b is ChatActionWatchingAnimations)
      if (COMPILE_CHECK) {
        ChatActionWatchingAnimations(
          this.emoji
        )
      }
      this.emoji.equalsOrEmpty(b.emoji)
    }
    else -> {
      assertChatAction_e6a90de7()
      throw unsupported(this)
    }
  }
}

fun ChatActionBar?.equalsTo(other: ChatActionBar?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ChatActionBarAddContact.CONSTRUCTOR,
    ChatActionBarInviteMembers.CONSTRUCTOR,
    ChatActionBarSharePhoneNumber.CONSTRUCTOR ->
      true // nothing to compare
    ChatActionBarBotInvite.CONSTRUCTOR -> {
      require(this is ChatActionBarBotInvite && b is ChatActionBarBotInvite)
      if (COMPILE_CHECK) {
        ChatActionBarBotInvite(
          this.canUnarchive,
          this.inviterUserId,
          this.ownerUserId
        )
      }
      this.canUnarchive == b.canUnarchive &&
      this.inviterUserId == b.inviterUserId &&
      this.ownerUserId == b.ownerUserId
    }
    ChatActionBarJoinRequest.CONSTRUCTOR -> {
      require(this is ChatActionBarJoinRequest && b is ChatActionBarJoinRequest)
      if (COMPILE_CHECK) {
        ChatActionBarJoinRequest(
          this.title,
          this.isChannel,
          this.requestDate
        )
      }
      this.isChannel == b.isChannel &&
      this.requestDate == b.requestDate &&
      this.title.equalsOrEmpty(b.title)
    }
    ChatActionBarReportAddBlock.CONSTRUCTOR -> {
      require(this is ChatActionBarReportAddBlock && b is ChatActionBarReportAddBlock)
      if (COMPILE_CHECK) {
        ChatActionBarReportAddBlock(
          this.canUnarchive,
          this.accountInfo
        )
      }
      this.canUnarchive == b.canUnarchive &&
      this.accountInfo.equalsTo(b.accountInfo)
    }
    ChatActionBarReportSpam.CONSTRUCTOR -> {
      require(this is ChatActionBarReportSpam && b is ChatActionBarReportSpam)
      if (COMPILE_CHECK) {
        ChatActionBarReportSpam(
          this.canUnarchive
        )
      }
      this.canUnarchive == b.canUnarchive
    }
    else -> {
      assertChatActionBar_8cc14ec5()
      throw unsupported(this)
    }
  }
}

fun ChatList?.equalsTo(other: ChatList?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ChatListArchive.CONSTRUCTOR,
    ChatListMain.CONSTRUCTOR ->
      true // nothing to compare
    ChatListFolder.CONSTRUCTOR -> {
      require(this is ChatListFolder && b is ChatListFolder)
      if (COMPILE_CHECK) {
        ChatListFolder(
          this.chatFolderId
        )
      }
      this.chatFolderId == b.chatFolderId
    }
    else -> {
      assertChatList_db6c93ab()
      throw unsupported(this)
    }
  }
}

fun ChatMemberStatus?.equalsTo(other: ChatMemberStatus?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ChatMemberStatusLeft.CONSTRUCTOR ->
      true // nothing to compare
    ChatMemberStatusAdministrator.CONSTRUCTOR -> {
      require(this is ChatMemberStatusAdministrator && b is ChatMemberStatusAdministrator)
      if (COMPILE_CHECK) {
        ChatMemberStatusAdministrator(
          this.canBeEdited,
          this.rights
        )
      }
      this.rights.equalsTo(b.rights)
      // ignored: this.canBeEdited == b.canBeEdited
    }
    ChatMemberStatusBanned.CONSTRUCTOR -> {
      require(this is ChatMemberStatusBanned && b is ChatMemberStatusBanned)
      if (COMPILE_CHECK) {
        ChatMemberStatusBanned(
          this.bannedUntilDate
        )
      }
      this.bannedUntilDate == b.bannedUntilDate
    }
    ChatMemberStatusCreator.CONSTRUCTOR -> {
      require(this is ChatMemberStatusCreator && b is ChatMemberStatusCreator)
      if (COMPILE_CHECK) {
        ChatMemberStatusCreator(
          this.isAnonymous,
          this.isMember
        )
      }
      this.isAnonymous == b.isAnonymous &&
      this.isMember == b.isMember
    }
    ChatMemberStatusMember.CONSTRUCTOR -> {
      require(this is ChatMemberStatusMember && b is ChatMemberStatusMember)
      if (COMPILE_CHECK) {
        ChatMemberStatusMember(
          this.memberUntilDate
        )
      }
      // ignored: this.memberUntilDate == b.memberUntilDate
      true // nothing to compare
    }
    ChatMemberStatusRestricted.CONSTRUCTOR -> {
      require(this is ChatMemberStatusRestricted && b is ChatMemberStatusRestricted)
      if (COMPILE_CHECK) {
        ChatMemberStatusRestricted(
          this.isMember,
          this.restrictedUntilDate,
          this.permissions
        )
      }
      this.isMember == b.isMember &&
      this.restrictedUntilDate == b.restrictedUntilDate &&
      this.permissions.equalsTo(b.permissions)
    }
    else -> {
      assertChatMemberStatus_33fc5755()
      throw unsupported(this)
    }
  }
}

fun ChatPhotoStickerType?.equalsTo(other: ChatPhotoStickerType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ChatPhotoStickerTypeCustomEmoji.CONSTRUCTOR -> {
      require(this is ChatPhotoStickerTypeCustomEmoji && b is ChatPhotoStickerTypeCustomEmoji)
      if (COMPILE_CHECK) {
        ChatPhotoStickerTypeCustomEmoji(
          this.customEmojiId
        )
      }
      this.customEmojiId == b.customEmojiId
    }
    ChatPhotoStickerTypeRegularOrMask.CONSTRUCTOR -> {
      require(this is ChatPhotoStickerTypeRegularOrMask && b is ChatPhotoStickerTypeRegularOrMask)
      if (COMPILE_CHECK) {
        ChatPhotoStickerTypeRegularOrMask(
          this.stickerSetId,
          this.stickerId
        )
      }
      this.stickerSetId == b.stickerSetId &&
      this.stickerId == b.stickerId
    }
    else -> {
      assertChatPhotoStickerType_b827816a()
      throw unsupported(this)
    }
  }
}

fun ChatSource?.equalsTo(other: ChatSource?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ChatSourceMtprotoProxy.CONSTRUCTOR ->
      true // nothing to compare
    ChatSourcePublicServiceAnnouncement.CONSTRUCTOR -> {
      require(this is ChatSourcePublicServiceAnnouncement && b is ChatSourcePublicServiceAnnouncement)
      if (COMPILE_CHECK) {
        ChatSourcePublicServiceAnnouncement(
          this.type,
          this.text
        )
      }
      this.type.equalsOrEmpty(b.type) &&
      this.text.equalsOrEmpty(b.text)
    }
    else -> {
      assertChatSource_12b21238()
      throw unsupported(this)
    }
  }
}

fun DateTimeFormattingType?.equalsTo(other: DateTimeFormattingType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    DateTimeFormattingTypeRelative.CONSTRUCTOR ->
      true // nothing to compare
    DateTimeFormattingTypeAbsolute.CONSTRUCTOR -> {
      require(this is DateTimeFormattingTypeAbsolute && b is DateTimeFormattingTypeAbsolute)
      if (COMPILE_CHECK) {
        DateTimeFormattingTypeAbsolute(
          this.timePrecision,
          this.datePrecision,
          this.showDayOfWeek
        )
      }
      this.showDayOfWeek == b.showDayOfWeek &&
      this.timePrecision.equalsTo(b.timePrecision) &&
      this.datePrecision.equalsTo(b.datePrecision)
    }
    else -> {
      assertDateTimeFormattingType_d84ef731()
      throw unsupported(this)
    }
  }
}

fun DateTimePartPrecision?.equalsTo(other: DateTimePartPrecision?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    DateTimePartPrecisionLong.CONSTRUCTOR,
    DateTimePartPrecisionNone.CONSTRUCTOR,
    DateTimePartPrecisionShort.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertDateTimePartPrecision_126814c6()
      throw unsupported(this)
    }
  }
}

fun DeviceToken?.equalsTo(other: DeviceToken?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    DeviceTokenApplePush.CONSTRUCTOR -> {
      require(this is DeviceTokenApplePush && b is DeviceTokenApplePush)
      if (COMPILE_CHECK) {
        DeviceTokenApplePush(
          this.deviceToken,
          this.isAppSandbox
        )
      }
      this.isAppSandbox == b.isAppSandbox &&
      this.deviceToken.equalsOrEmpty(b.deviceToken)
    }
    DeviceTokenApplePushVoIP.CONSTRUCTOR -> {
      require(this is DeviceTokenApplePushVoIP && b is DeviceTokenApplePushVoIP)
      if (COMPILE_CHECK) {
        DeviceTokenApplePushVoIP(
          this.deviceToken,
          this.isAppSandbox,
          this.encrypt
        )
      }
      this.isAppSandbox == b.isAppSandbox &&
      this.encrypt == b.encrypt &&
      this.deviceToken.equalsOrEmpty(b.deviceToken)
    }
    DeviceTokenBlackBerryPush.CONSTRUCTOR -> {
      require(this is DeviceTokenBlackBerryPush && b is DeviceTokenBlackBerryPush)
      if (COMPILE_CHECK) {
        DeviceTokenBlackBerryPush(
          this.token
        )
      }
      this.token.equalsOrEmpty(b.token)
    }
    DeviceTokenFirebaseCloudMessaging.CONSTRUCTOR -> {
      require(this is DeviceTokenFirebaseCloudMessaging && b is DeviceTokenFirebaseCloudMessaging)
      if (COMPILE_CHECK) {
        DeviceTokenFirebaseCloudMessaging(
          this.token,
          this.encrypt
        )
      }
      this.encrypt == b.encrypt &&
      this.token.equalsOrEmpty(b.token)
    }
    DeviceTokenHuaweiPush.CONSTRUCTOR -> {
      require(this is DeviceTokenHuaweiPush && b is DeviceTokenHuaweiPush)
      if (COMPILE_CHECK) {
        DeviceTokenHuaweiPush(
          this.token,
          this.encrypt
        )
      }
      this.encrypt == b.encrypt &&
      this.token.equalsOrEmpty(b.token)
    }
    DeviceTokenMicrosoftPush.CONSTRUCTOR -> {
      require(this is DeviceTokenMicrosoftPush && b is DeviceTokenMicrosoftPush)
      if (COMPILE_CHECK) {
        DeviceTokenMicrosoftPush(
          this.channelUri
        )
      }
      this.channelUri.equalsOrEmpty(b.channelUri)
    }
    DeviceTokenMicrosoftPushVoIP.CONSTRUCTOR -> {
      require(this is DeviceTokenMicrosoftPushVoIP && b is DeviceTokenMicrosoftPushVoIP)
      if (COMPILE_CHECK) {
        DeviceTokenMicrosoftPushVoIP(
          this.channelUri
        )
      }
      this.channelUri.equalsOrEmpty(b.channelUri)
    }
    DeviceTokenSimplePush.CONSTRUCTOR -> {
      require(this is DeviceTokenSimplePush && b is DeviceTokenSimplePush)
      if (COMPILE_CHECK) {
        DeviceTokenSimplePush(
          this.endpoint
        )
      }
      this.endpoint.equalsOrEmpty(b.endpoint)
    }
    DeviceTokenTizenPush.CONSTRUCTOR -> {
      require(this is DeviceTokenTizenPush && b is DeviceTokenTizenPush)
      if (COMPILE_CHECK) {
        DeviceTokenTizenPush(
          this.regId
        )
      }
      this.regId.equalsOrEmpty(b.regId)
    }
    DeviceTokenUbuntuPush.CONSTRUCTOR -> {
      require(this is DeviceTokenUbuntuPush && b is DeviceTokenUbuntuPush)
      if (COMPILE_CHECK) {
        DeviceTokenUbuntuPush(
          this.token
        )
      }
      this.token.equalsOrEmpty(b.token)
    }
    DeviceTokenWebPush.CONSTRUCTOR -> {
      require(this is DeviceTokenWebPush && b is DeviceTokenWebPush)
      if (COMPILE_CHECK) {
        DeviceTokenWebPush(
          this.endpoint,
          this.p256dhBase64url,
          this.authBase64url
        )
      }
      this.endpoint.equalsOrEmpty(b.endpoint) &&
      this.p256dhBase64url.equalsOrEmpty(b.p256dhBase64url) &&
      this.authBase64url.equalsOrEmpty(b.authBase64url)
    }
    DeviceTokenWindowsPush.CONSTRUCTOR -> {
      require(this is DeviceTokenWindowsPush && b is DeviceTokenWindowsPush)
      if (COMPILE_CHECK) {
        DeviceTokenWindowsPush(
          this.accessToken
        )
      }
      this.accessToken.equalsOrEmpty(b.accessToken)
    }
    else -> {
      assertDeviceToken_de4a4f61()
      throw unsupported(this)
    }
  }
}

@OptIn(ExperimentalContracts::class)
fun DraftMessageContent?.equalsTo(other: DraftMessageContent?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    DraftMessageContentInputRichMessage.CONSTRUCTOR -> {
      require(this is DraftMessageContentInputRichMessage && b is DraftMessageContentInputRichMessage)
      if (COMPILE_CHECK) {
        DraftMessageContentInputRichMessage(
          this.message
        )
      }
      this.message.equalsTo(b.message)
    }
    DraftMessageContentRichMessage.CONSTRUCTOR -> {
      require(this is DraftMessageContentRichMessage && b is DraftMessageContentRichMessage)
      if (COMPILE_CHECK) {
        DraftMessageContentRichMessage(
          this.message
        )
      }
      this.message.equalsTo(b.message)
    }
    DraftMessageContentText.CONSTRUCTOR -> {
      require(this is DraftMessageContentText && b is DraftMessageContentText)
      if (COMPILE_CHECK) {
        DraftMessageContentText(
          this.text,
          this.linkPreviewOptions
        )
      }
      this.text.equalsTo(b.text) &&
      this.linkPreviewOptions.equalsTo(b.linkPreviewOptions)
    }
    DraftMessageContentVideoNote.CONSTRUCTOR -> {
      require(this is DraftMessageContentVideoNote && b is DraftMessageContentVideoNote)
      if (COMPILE_CHECK) {
        DraftMessageContentVideoNote(
          this.filePath,
          this.duration,
          this.length,
          this.selfDestructType
        )
      }
      this.duration == b.duration &&
      this.length == b.length &&
      this.filePath.equalsOrEmpty(b.filePath) &&
      this.selfDestructType.equalsTo(b.selfDestructType)
    }
    DraftMessageContentVoiceNote.CONSTRUCTOR -> {
      require(this is DraftMessageContentVoiceNote && b is DraftMessageContentVoiceNote)
      if (COMPILE_CHECK) {
        DraftMessageContentVoiceNote(
          this.filePath,
          this.duration,
          this.waveform,
          this.selfDestructType
        )
      }
      this.duration == b.duration &&
      this.filePath.equalsOrEmpty(b.filePath) &&
      this.selfDestructType.equalsTo(b.selfDestructType) &&
      this.waveform.contentEqualsOrEmpty(b.waveform)
    }
    else -> {
      assertDraftMessageContent_f690069b()
      throw unsupported(this)
    }
  }
}

fun InlineKeyboardButtonType?.equalsTo(other: InlineKeyboardButtonType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    InlineKeyboardButtonTypeBuy.CONSTRUCTOR,
    InlineKeyboardButtonTypeCallbackGame.CONSTRUCTOR,
    InlineKeyboardButtonTypeDisabled.CONSTRUCTOR ->
      true // nothing to compare
    InlineKeyboardButtonTypeCallback.CONSTRUCTOR -> {
      require(this is InlineKeyboardButtonTypeCallback && b is InlineKeyboardButtonTypeCallback)
      if (COMPILE_CHECK) {
        InlineKeyboardButtonTypeCallback(
          this.data
        )
      }
      this.data.contentEqualsOrEmpty(b.data)
    }
    InlineKeyboardButtonTypeCallbackWithPassword.CONSTRUCTOR -> {
      require(this is InlineKeyboardButtonTypeCallbackWithPassword && b is InlineKeyboardButtonTypeCallbackWithPassword)
      if (COMPILE_CHECK) {
        InlineKeyboardButtonTypeCallbackWithPassword(
          this.data
        )
      }
      this.data.contentEqualsOrEmpty(b.data)
    }
    InlineKeyboardButtonTypeCopyText.CONSTRUCTOR -> {
      require(this is InlineKeyboardButtonTypeCopyText && b is InlineKeyboardButtonTypeCopyText)
      if (COMPILE_CHECK) {
        InlineKeyboardButtonTypeCopyText(
          this.text
        )
      }
      this.text.equalsOrEmpty(b.text)
    }
    InlineKeyboardButtonTypeLoginUrl.CONSTRUCTOR -> {
      require(this is InlineKeyboardButtonTypeLoginUrl && b is InlineKeyboardButtonTypeLoginUrl)
      if (COMPILE_CHECK) {
        InlineKeyboardButtonTypeLoginUrl(
          this.url,
          this.id,
          this.forwardText
        )
      }
      this.id == b.id &&
      this.url.equalsOrEmpty(b.url) &&
      this.forwardText.equalsOrEmpty(b.forwardText)
    }
    InlineKeyboardButtonTypeSwitchInline.CONSTRUCTOR -> {
      require(this is InlineKeyboardButtonTypeSwitchInline && b is InlineKeyboardButtonTypeSwitchInline)
      if (COMPILE_CHECK) {
        InlineKeyboardButtonTypeSwitchInline(
          this.query,
          this.targetChat
        )
      }
      this.query.equalsOrEmpty(b.query) &&
      this.targetChat.equalsTo(b.targetChat)
    }
    InlineKeyboardButtonTypeUrl.CONSTRUCTOR -> {
      require(this is InlineKeyboardButtonTypeUrl && b is InlineKeyboardButtonTypeUrl)
      if (COMPILE_CHECK) {
        InlineKeyboardButtonTypeUrl(
          this.url
        )
      }
      this.url.equalsOrEmpty(b.url)
    }
    InlineKeyboardButtonTypeUser.CONSTRUCTOR -> {
      require(this is InlineKeyboardButtonTypeUser && b is InlineKeyboardButtonTypeUser)
      if (COMPILE_CHECK) {
        InlineKeyboardButtonTypeUser(
          this.userId
        )
      }
      this.userId == b.userId
    }
    InlineKeyboardButtonTypeWebApp.CONSTRUCTOR -> {
      require(this is InlineKeyboardButtonTypeWebApp && b is InlineKeyboardButtonTypeWebApp)
      if (COMPILE_CHECK) {
        InlineKeyboardButtonTypeWebApp(
          this.url
        )
      }
      this.url.equalsOrEmpty(b.url)
    }
    else -> {
      assertInlineKeyboardButtonType_3a46e70a()
      throw unsupported(this)
    }
  }
}

fun InputFile?.equalsTo(other: InputFile?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    InputFileGenerated.CONSTRUCTOR -> {
      require(this is InputFileGenerated && b is InputFileGenerated)
      if (COMPILE_CHECK) {
        InputFileGenerated(
          this.originalPath,
          this.conversion,
          this.expectedSize
        )
      }
      this.expectedSize == b.expectedSize &&
      this.originalPath.equalsOrEmpty(b.originalPath) &&
      this.conversion.equalsOrEmpty(b.conversion)
    }
    InputFileId.CONSTRUCTOR -> {
      require(this is InputFileId && b is InputFileId)
      if (COMPILE_CHECK) {
        InputFileId(
          this.id
        )
      }
      this.id == b.id
    }
    InputFileLocal.CONSTRUCTOR -> {
      require(this is InputFileLocal && b is InputFileLocal)
      if (COMPILE_CHECK) {
        InputFileLocal(
          this.path
        )
      }
      this.path.equalsOrEmpty(b.path)
    }
    InputFileRemote.CONSTRUCTOR -> {
      require(this is InputFileRemote && b is InputFileRemote)
      if (COMPILE_CHECK) {
        InputFileRemote(
          this.id
        )
      }
      this.id.equalsOrEmpty(b.id)
    }
    else -> {
      assertInputFile_ea011173()
      throw unsupported(this)
    }
  }
}

@OptIn(ExperimentalContracts::class)
fun InputMessageContent?.equalsTo(other: InputMessageContent?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    InputMessageAnimation.CONSTRUCTOR -> {
      require(this is InputMessageAnimation && b is InputMessageAnimation)
      if (COMPILE_CHECK) {
        InputMessageAnimation(
          this.animation,
          this.caption,
          this.showCaptionAboveMedia,
          this.hasSpoiler
        )
      }
      this.showCaptionAboveMedia == b.showCaptionAboveMedia &&
      this.hasSpoiler == b.hasSpoiler &&
      this.animation.equalsTo(b.animation) &&
      this.caption.equalsTo(b.caption)
    }
    InputMessageAudio.CONSTRUCTOR -> {
      require(this is InputMessageAudio && b is InputMessageAudio)
      if (COMPILE_CHECK) {
        InputMessageAudio(
          this.audio,
          this.caption
        )
      }
      this.audio.equalsTo(b.audio) &&
      this.caption.equalsTo(b.caption)
    }
    InputMessageChecklist.CONSTRUCTOR -> {
      require(this is InputMessageChecklist && b is InputMessageChecklist)
      if (COMPILE_CHECK) {
        InputMessageChecklist(
          this.checklist
        )
      }
      this.checklist.equalsTo(b.checklist)
    }
    InputMessageContact.CONSTRUCTOR -> {
      require(this is InputMessageContact && b is InputMessageContact)
      if (COMPILE_CHECK) {
        InputMessageContact(
          this.contact
        )
      }
      this.contact.equalsTo(b.contact)
    }
    InputMessageDice.CONSTRUCTOR -> {
      require(this is InputMessageDice && b is InputMessageDice)
      if (COMPILE_CHECK) {
        InputMessageDice(
          this.emoji,
          this.clearDraft
        )
      }
      this.clearDraft == b.clearDraft &&
      this.emoji.equalsOrEmpty(b.emoji)
    }
    InputMessageDocument.CONSTRUCTOR -> {
      require(this is InputMessageDocument && b is InputMessageDocument)
      if (COMPILE_CHECK) {
        InputMessageDocument(
          this.document,
          this.caption
        )
      }
      this.document.equalsTo(b.document) &&
      this.caption.equalsTo(b.caption)
    }
    InputMessageForwarded.CONSTRUCTOR -> {
      require(this is InputMessageForwarded && b is InputMessageForwarded)
      if (COMPILE_CHECK) {
        InputMessageForwarded(
          this.fromChatId,
          this.messageId,
          this.inGameShare,
          this.replaceVideoStartTimestamp,
          this.newVideoStartTimestamp,
          this.copyOptions
        )
      }
      this.fromChatId == b.fromChatId &&
      this.messageId == b.messageId &&
      this.inGameShare == b.inGameShare &&
      this.replaceVideoStartTimestamp == b.replaceVideoStartTimestamp &&
      this.newVideoStartTimestamp == b.newVideoStartTimestamp &&
      this.copyOptions.equalsTo(b.copyOptions)
    }
    InputMessageGame.CONSTRUCTOR -> {
      require(this is InputMessageGame && b is InputMessageGame)
      if (COMPILE_CHECK) {
        InputMessageGame(
          this.botUserId,
          this.gameShortName
        )
      }
      this.botUserId == b.botUserId &&
      this.gameShortName.equalsOrEmpty(b.gameShortName)
    }
    InputMessageInvoice.CONSTRUCTOR -> {
      require(this is InputMessageInvoice && b is InputMessageInvoice)
      if (COMPILE_CHECK) {
        InputMessageInvoice(
          this.invoice,
          this.title,
          this.description,
          this.photoUrl,
          this.photoSize,
          this.photoWidth,
          this.photoHeight,
          this.payload,
          this.providerToken,
          this.providerData,
          this.startParameter,
          this.paidMedia,
          this.paidMediaCaption
        )
      }
      this.photoSize == b.photoSize &&
      this.photoWidth == b.photoWidth &&
      this.photoHeight == b.photoHeight &&
      this.invoice.equalsTo(b.invoice) &&
      this.title.equalsOrEmpty(b.title) &&
      this.description.equalsOrEmpty(b.description) &&
      this.photoUrl.equalsOrEmpty(b.photoUrl) &&
      this.providerToken.equalsOrEmpty(b.providerToken) &&
      this.providerData.equalsOrEmpty(b.providerData) &&
      this.startParameter.equalsOrEmpty(b.startParameter) &&
      this.paidMedia.equalsTo(b.paidMedia) &&
      this.paidMediaCaption.equalsTo(b.paidMediaCaption) &&
      this.payload.contentEqualsOrEmpty(b.payload)
    }
    InputMessageLiveLocation.CONSTRUCTOR -> {
      require(this is InputMessageLiveLocation && b is InputMessageLiveLocation)
      if (COMPILE_CHECK) {
        InputMessageLiveLocation(
          this.location
        )
      }
      this.location.equalsTo(b.location)
    }
    InputMessageLocation.CONSTRUCTOR -> {
      require(this is InputMessageLocation && b is InputMessageLocation)
      if (COMPILE_CHECK) {
        InputMessageLocation(
          this.location
        )
      }
      this.location.equalsTo(b.location)
    }
    InputMessagePaidMedia.CONSTRUCTOR -> {
      require(this is InputMessagePaidMedia && b is InputMessagePaidMedia)
      if (COMPILE_CHECK) {
        InputMessagePaidMedia(
          this.starCount,
          this.paidMedia,
          this.caption,
          this.showCaptionAboveMedia,
          this.payload
        )
      }
      this.starCount == b.starCount &&
      this.showCaptionAboveMedia == b.showCaptionAboveMedia &&
      this.paidMedia.equalsTo(b.paidMedia) &&
      this.caption.equalsTo(b.caption) &&
      this.payload.equalsOrEmpty(b.payload)
    }
    InputMessagePhoto.CONSTRUCTOR -> {
      require(this is InputMessagePhoto && b is InputMessagePhoto)
      if (COMPILE_CHECK) {
        InputMessagePhoto(
          this.photo,
          this.caption,
          this.showCaptionAboveMedia,
          this.selfDestructType,
          this.hasSpoiler
        )
      }
      this.showCaptionAboveMedia == b.showCaptionAboveMedia &&
      this.hasSpoiler == b.hasSpoiler &&
      this.photo.equalsTo(b.photo) &&
      this.caption.equalsTo(b.caption) &&
      this.selfDestructType.equalsTo(b.selfDestructType)
    }
    InputMessagePoll.CONSTRUCTOR -> {
      require(this is InputMessagePoll && b is InputMessagePoll)
      if (COMPILE_CHECK) {
        InputMessagePoll(
          this.question,
          this.options,
          this.description,
          this.media,
          this.isAnonymous,
          this.allowsMultipleAnswers,
          this.allowsRevoting,
          this.membersOnly,
          this.countryCodes,
          this.shuffleOptions,
          this.hideResultsUntilCloses,
          this.type,
          this.openPeriod,
          this.closeDate,
          this.isClosed
        )
      }
      this.isAnonymous == b.isAnonymous &&
      this.allowsMultipleAnswers == b.allowsMultipleAnswers &&
      this.allowsRevoting == b.allowsRevoting &&
      this.membersOnly == b.membersOnly &&
      this.shuffleOptions == b.shuffleOptions &&
      this.hideResultsUntilCloses == b.hideResultsUntilCloses &&
      this.openPeriod == b.openPeriod &&
      this.closeDate == b.closeDate &&
      this.isClosed == b.isClosed &&
      this.question.equalsTo(b.question) &&
      this.options.equalsTo(b.options) &&
      this.description.equalsTo(b.description) &&
      this.media.equalsTo(b.media) &&
      this.type.equalsTo(b.type) &&
      this.countryCodes.contentEqualsOrEmpty(b.countryCodes)
    }
    InputMessageRichMessage.CONSTRUCTOR -> {
      require(this is InputMessageRichMessage && b is InputMessageRichMessage)
      if (COMPILE_CHECK) {
        InputMessageRichMessage(
          this.message,
          this.clearDraft
        )
      }
      this.clearDraft == b.clearDraft &&
      this.message.equalsTo(b.message)
    }
    InputMessageSharedWidget.CONSTRUCTOR -> {
      require(this is InputMessageSharedWidget && b is InputMessageSharedWidget)
      if (COMPILE_CHECK) {
        InputMessageSharedWidget(
          this.widgetId,
          this.chatData,
          this.caption,
          this.showCaptionAboveMedia
        )
      }
      this.widgetId == b.widgetId &&
      this.showCaptionAboveMedia == b.showCaptionAboveMedia &&
      this.chatData.equalsOrEmpty(b.chatData) &&
      this.caption.equalsTo(b.caption)
    }
    InputMessageStakeDice.CONSTRUCTOR -> {
      require(this is InputMessageStakeDice && b is InputMessageStakeDice)
      if (COMPILE_CHECK) {
        InputMessageStakeDice(
          this.stateHash,
          this.stakeGramAmount,
          this.clearDraft
        )
      }
      this.stakeGramAmount == b.stakeGramAmount &&
      this.clearDraft == b.clearDraft &&
      this.stateHash.equalsOrEmpty(b.stateHash)
    }
    InputMessageSticker.CONSTRUCTOR -> {
      require(this is InputMessageSticker && b is InputMessageSticker)
      if (COMPILE_CHECK) {
        InputMessageSticker(
          this.sticker,
          this.emoji
        )
      }
      this.sticker.equalsTo(b.sticker) &&
      this.emoji.equalsOrEmpty(b.emoji)
    }
    InputMessageStory.CONSTRUCTOR -> {
      require(this is InputMessageStory && b is InputMessageStory)
      if (COMPILE_CHECK) {
        InputMessageStory(
          this.storyPosterChatId,
          this.storyId
        )
      }
      this.storyPosterChatId == b.storyPosterChatId &&
      this.storyId == b.storyId
    }
    InputMessageText.CONSTRUCTOR -> {
      require(this is InputMessageText && b is InputMessageText)
      if (COMPILE_CHECK) {
        InputMessageText(
          this.text,
          this.linkPreviewOptions,
          this.clearDraft
        )
      }
      this.clearDraft == b.clearDraft &&
      this.text.equalsTo(b.text) &&
      this.linkPreviewOptions.equalsTo(b.linkPreviewOptions)
    }
    InputMessageVenue.CONSTRUCTOR -> {
      require(this is InputMessageVenue && b is InputMessageVenue)
      if (COMPILE_CHECK) {
        InputMessageVenue(
          this.venue
        )
      }
      this.venue.equalsTo(b.venue)
    }
    InputMessageVideo.CONSTRUCTOR -> {
      require(this is InputMessageVideo && b is InputMessageVideo)
      if (COMPILE_CHECK) {
        InputMessageVideo(
          this.video,
          this.caption,
          this.showCaptionAboveMedia,
          this.selfDestructType,
          this.hasSpoiler
        )
      }
      this.showCaptionAboveMedia == b.showCaptionAboveMedia &&
      this.hasSpoiler == b.hasSpoiler &&
      this.video.equalsTo(b.video) &&
      this.caption.equalsTo(b.caption) &&
      this.selfDestructType.equalsTo(b.selfDestructType)
    }
    InputMessageVideoNote.CONSTRUCTOR -> {
      require(this is InputMessageVideoNote && b is InputMessageVideoNote)
      if (COMPILE_CHECK) {
        InputMessageVideoNote(
          this.videoNote,
          this.selfDestructType
        )
      }
      this.videoNote.equalsTo(b.videoNote) &&
      this.selfDestructType.equalsTo(b.selfDestructType)
    }
    InputMessageVoiceNote.CONSTRUCTOR -> {
      require(this is InputMessageVoiceNote && b is InputMessageVoiceNote)
      if (COMPILE_CHECK) {
        InputMessageVoiceNote(
          this.voiceNote,
          this.caption,
          this.selfDestructType
        )
      }
      this.voiceNote.equalsTo(b.voiceNote) &&
      this.caption.equalsTo(b.caption) &&
      this.selfDestructType.equalsTo(b.selfDestructType)
    }
    InputMessageWidget.CONSTRUCTOR -> {
      require(this is InputMessageWidget && b is InputMessageWidget)
      if (COMPILE_CHECK) {
        InputMessageWidget(
          this.width,
          this.height,
          this.html,
          this.publicData,
          this.chatData,
          this.caption,
          this.showCaptionAboveMedia,
          this.allowQueries,
          this.isShared
        )
      }
      this.width == b.width &&
      this.height == b.height &&
      this.showCaptionAboveMedia == b.showCaptionAboveMedia &&
      this.allowQueries == b.allowQueries &&
      this.isShared == b.isShared &&
      this.html.equalsOrEmpty(b.html) &&
      this.publicData.equalsOrEmpty(b.publicData) &&
      this.chatData.equalsOrEmpty(b.chatData) &&
      this.caption.equalsTo(b.caption)
    }
    else -> {
      assertInputMessageContent_758b3691()
      throw unsupported(this)
    }
  }
}

fun InputPageBlock?.equalsTo(other: InputPageBlock?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    InputPageBlockDivider.CONSTRUCTOR ->
      true // nothing to compare
    InputPageBlockAnchor.CONSTRUCTOR -> {
      require(this is InputPageBlockAnchor && b is InputPageBlockAnchor)
      if (COMPILE_CHECK) {
        InputPageBlockAnchor(
          this.name
        )
      }
      this.name.equalsOrEmpty(b.name)
    }
    InputPageBlockAnimation.CONSTRUCTOR -> {
      require(this is InputPageBlockAnimation && b is InputPageBlockAnimation)
      if (COMPILE_CHECK) {
        InputPageBlockAnimation(
          this.animation,
          this.caption,
          this.hasSpoiler
        )
      }
      this.hasSpoiler == b.hasSpoiler &&
      this.animation.equalsTo(b.animation) &&
      this.caption.equalsTo(b.caption)
    }
    InputPageBlockAudio.CONSTRUCTOR -> {
      require(this is InputPageBlockAudio && b is InputPageBlockAudio)
      if (COMPILE_CHECK) {
        InputPageBlockAudio(
          this.audio,
          this.caption
        )
      }
      this.audio.equalsTo(b.audio) &&
      this.caption.equalsTo(b.caption)
    }
    InputPageBlockBlockQuote.CONSTRUCTOR -> {
      require(this is InputPageBlockBlockQuote && b is InputPageBlockBlockQuote)
      if (COMPILE_CHECK) {
        InputPageBlockBlockQuote(
          this.blocks,
          this.credit
        )
      }
      this.blocks.equalsTo(b.blocks) &&
      this.credit.equalsTo(b.credit)
    }
    InputPageBlockButtonRow.CONSTRUCTOR -> {
      require(this is InputPageBlockButtonRow && b is InputPageBlockButtonRow)
      if (COMPILE_CHECK) {
        InputPageBlockButtonRow(
          this.buttons,
          this.align
        )
      }
      this.buttons.equalsTo(b.buttons) &&
      this.align.equalsTo(b.align)
    }
    InputPageBlockCollage.CONSTRUCTOR -> {
      require(this is InputPageBlockCollage && b is InputPageBlockCollage)
      if (COMPILE_CHECK) {
        InputPageBlockCollage(
          this.blocks,
          this.caption
        )
      }
      this.blocks.equalsTo(b.blocks) &&
      this.caption.equalsTo(b.caption)
    }
    InputPageBlockDetails.CONSTRUCTOR -> {
      require(this is InputPageBlockDetails && b is InputPageBlockDetails)
      if (COMPILE_CHECK) {
        InputPageBlockDetails(
          this.header,
          this.blocks,
          this.isOpen
        )
      }
      this.isOpen == b.isOpen &&
      this.header.equalsTo(b.header) &&
      this.blocks.equalsTo(b.blocks)
    }
    InputPageBlockDocument.CONSTRUCTOR -> {
      require(this is InputPageBlockDocument && b is InputPageBlockDocument)
      if (COMPILE_CHECK) {
        InputPageBlockDocument(
          this.document,
          this.caption
        )
      }
      this.document.equalsTo(b.document) &&
      this.caption.equalsTo(b.caption)
    }
    InputPageBlockExpandableBlockQuote.CONSTRUCTOR -> {
      require(this is InputPageBlockExpandableBlockQuote && b is InputPageBlockExpandableBlockQuote)
      if (COMPILE_CHECK) {
        InputPageBlockExpandableBlockQuote(
          this.blocks,
          this.credit
        )
      }
      this.blocks.equalsTo(b.blocks) &&
      this.credit.equalsTo(b.credit)
    }
    InputPageBlockFooter.CONSTRUCTOR -> {
      require(this is InputPageBlockFooter && b is InputPageBlockFooter)
      if (COMPILE_CHECK) {
        InputPageBlockFooter(
          this.footer
        )
      }
      this.footer.equalsTo(b.footer)
    }
    InputPageBlockList.CONSTRUCTOR -> {
      require(this is InputPageBlockList && b is InputPageBlockList)
      if (COMPILE_CHECK) {
        InputPageBlockList(
          this.items
        )
      }
      this.items.equalsTo(b.items)
    }
    InputPageBlockMap.CONSTRUCTOR -> {
      require(this is InputPageBlockMap && b is InputPageBlockMap)
      if (COMPILE_CHECK) {
        InputPageBlockMap(
          this.location,
          this.zoom,
          this.width,
          this.height,
          this.caption
        )
      }
      this.zoom == b.zoom &&
      this.width == b.width &&
      this.height == b.height &&
      this.location.equalsTo(b.location) &&
      this.caption.equalsTo(b.caption)
    }
    InputPageBlockMathematicalExpression.CONSTRUCTOR -> {
      require(this is InputPageBlockMathematicalExpression && b is InputPageBlockMathematicalExpression)
      if (COMPILE_CHECK) {
        InputPageBlockMathematicalExpression(
          this.expression
        )
      }
      this.expression.equalsOrEmpty(b.expression)
    }
    InputPageBlockParagraph.CONSTRUCTOR -> {
      require(this is InputPageBlockParagraph && b is InputPageBlockParagraph)
      if (COMPILE_CHECK) {
        InputPageBlockParagraph(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    InputPageBlockPhoto.CONSTRUCTOR -> {
      require(this is InputPageBlockPhoto && b is InputPageBlockPhoto)
      if (COMPILE_CHECK) {
        InputPageBlockPhoto(
          this.photo,
          this.caption,
          this.hasSpoiler
        )
      }
      this.hasSpoiler == b.hasSpoiler &&
      this.photo.equalsTo(b.photo) &&
      this.caption.equalsTo(b.caption)
    }
    InputPageBlockPreformatted.CONSTRUCTOR -> {
      require(this is InputPageBlockPreformatted && b is InputPageBlockPreformatted)
      if (COMPILE_CHECK) {
        InputPageBlockPreformatted(
          this.text,
          this.language
        )
      }
      this.text.equalsTo(b.text) &&
      this.language.equalsOrEmpty(b.language)
    }
    InputPageBlockPullQuote.CONSTRUCTOR -> {
      require(this is InputPageBlockPullQuote && b is InputPageBlockPullQuote)
      if (COMPILE_CHECK) {
        InputPageBlockPullQuote(
          this.text,
          this.credit
        )
      }
      this.text.equalsTo(b.text) &&
      this.credit.equalsTo(b.credit)
    }
    InputPageBlockSectionHeading.CONSTRUCTOR -> {
      require(this is InputPageBlockSectionHeading && b is InputPageBlockSectionHeading)
      if (COMPILE_CHECK) {
        InputPageBlockSectionHeading(
          this.text,
          this.size
        )
      }
      this.size == b.size &&
      this.text.equalsTo(b.text)
    }
    InputPageBlockSlideshow.CONSTRUCTOR -> {
      require(this is InputPageBlockSlideshow && b is InputPageBlockSlideshow)
      if (COMPILE_CHECK) {
        InputPageBlockSlideshow(
          this.blocks,
          this.caption
        )
      }
      this.blocks.equalsTo(b.blocks) &&
      this.caption.equalsTo(b.caption)
    }
    InputPageBlockTable.CONSTRUCTOR -> {
      require(this is InputPageBlockTable && b is InputPageBlockTable)
      if (COMPILE_CHECK) {
        InputPageBlockTable(
          this.caption,
          this.cells,
          this.isBordered,
          this.isStriped,
          this.isCompact
        )
      }
      this.isBordered == b.isBordered &&
      this.isStriped == b.isStriped &&
      this.isCompact == b.isCompact &&
      this.caption.equalsTo(b.caption) &&
      this.cells.equalsTo(b.cells)
    }
    InputPageBlockThinking.CONSTRUCTOR -> {
      require(this is InputPageBlockThinking && b is InputPageBlockThinking)
      if (COMPILE_CHECK) {
        InputPageBlockThinking(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    InputPageBlockVideo.CONSTRUCTOR -> {
      require(this is InputPageBlockVideo && b is InputPageBlockVideo)
      if (COMPILE_CHECK) {
        InputPageBlockVideo(
          this.video,
          this.caption,
          this.hasSpoiler
        )
      }
      this.hasSpoiler == b.hasSpoiler &&
      this.video.equalsTo(b.video) &&
      this.caption.equalsTo(b.caption)
    }
    InputPageBlockVoiceNote.CONSTRUCTOR -> {
      require(this is InputPageBlockVoiceNote && b is InputPageBlockVoiceNote)
      if (COMPILE_CHECK) {
        InputPageBlockVoiceNote(
          this.voiceNote,
          this.caption
        )
      }
      this.voiceNote.equalsTo(b.voiceNote) &&
      this.caption.equalsTo(b.caption)
    }
    else -> {
      assertInputPageBlock_4e0f453e()
      throw unsupported(this)
    }
  }
}

fun Array<InputPageBlock>?.equalsTo(other: Array<InputPageBlock>?): Boolean = 
  this.contentEqualsOrEmpty(other, InputPageBlock::equalsTo)
fun InputPaidMediaType?.equalsTo(other: InputPaidMediaType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    InputPaidMediaTypePhoto.CONSTRUCTOR -> {
      require(this is InputPaidMediaTypePhoto && b is InputPaidMediaTypePhoto)
      if (COMPILE_CHECK) {
        InputPaidMediaTypePhoto(
          this.video
        )
      }
      this.video.equalsTo(b.video)
    }
    InputPaidMediaTypeVideo.CONSTRUCTOR -> {
      require(this is InputPaidMediaTypeVideo && b is InputPaidMediaTypeVideo)
      if (COMPILE_CHECK) {
        InputPaidMediaTypeVideo(
          this.cover,
          this.startTimestamp,
          this.duration,
          this.supportsStreaming
        )
      }
      this.startTimestamp == b.startTimestamp &&
      this.duration == b.duration &&
      this.supportsStreaming == b.supportsStreaming &&
      this.cover.equalsTo(b.cover)
    }
    else -> {
      assertInputPaidMediaType_7f9deae6()
      throw unsupported(this)
    }
  }
}

fun InputPollMedia?.equalsTo(other: InputPollMedia?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    InputPollMediaAnimation.CONSTRUCTOR -> {
      require(this is InputPollMediaAnimation && b is InputPollMediaAnimation)
      if (COMPILE_CHECK) {
        InputPollMediaAnimation(
          this.animation
        )
      }
      this.animation.equalsTo(b.animation)
    }
    InputPollMediaAudio.CONSTRUCTOR -> {
      require(this is InputPollMediaAudio && b is InputPollMediaAudio)
      if (COMPILE_CHECK) {
        InputPollMediaAudio(
          this.audio
        )
      }
      this.audio.equalsTo(b.audio)
    }
    InputPollMediaDocument.CONSTRUCTOR -> {
      require(this is InputPollMediaDocument && b is InputPollMediaDocument)
      if (COMPILE_CHECK) {
        InputPollMediaDocument(
          this.document
        )
      }
      this.document.equalsTo(b.document)
    }
    InputPollMediaLink.CONSTRUCTOR -> {
      require(this is InputPollMediaLink && b is InputPollMediaLink)
      if (COMPILE_CHECK) {
        InputPollMediaLink(
          this.url
        )
      }
      this.url.equalsOrEmpty(b.url)
    }
    InputPollMediaLocation.CONSTRUCTOR -> {
      require(this is InputPollMediaLocation && b is InputPollMediaLocation)
      if (COMPILE_CHECK) {
        InputPollMediaLocation(
          this.location
        )
      }
      this.location.equalsTo(b.location)
    }
    InputPollMediaPhoto.CONSTRUCTOR -> {
      require(this is InputPollMediaPhoto && b is InputPollMediaPhoto)
      if (COMPILE_CHECK) {
        InputPollMediaPhoto(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    InputPollMediaSticker.CONSTRUCTOR -> {
      require(this is InputPollMediaSticker && b is InputPollMediaSticker)
      if (COMPILE_CHECK) {
        InputPollMediaSticker(
          this.sticker
        )
      }
      this.sticker.equalsTo(b.sticker)
    }
    InputPollMediaVenue.CONSTRUCTOR -> {
      require(this is InputPollMediaVenue && b is InputPollMediaVenue)
      if (COMPILE_CHECK) {
        InputPollMediaVenue(
          this.venue
        )
      }
      this.venue.equalsTo(b.venue)
    }
    InputPollMediaVideo.CONSTRUCTOR -> {
      require(this is InputPollMediaVideo && b is InputPollMediaVideo)
      if (COMPILE_CHECK) {
        InputPollMediaVideo(
          this.video
        )
      }
      this.video.equalsTo(b.video)
    }
    else -> {
      assertInputPollMedia_ad2f2872()
      throw unsupported(this)
    }
  }
}

@OptIn(ExperimentalContracts::class)
fun InputPollType?.equalsTo(other: InputPollType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    InputPollTypeQuiz.CONSTRUCTOR -> {
      require(this is InputPollTypeQuiz && b is InputPollTypeQuiz)
      if (COMPILE_CHECK) {
        InputPollTypeQuiz(
          this.correctOptionIds,
          this.explanation,
          this.explanationMedia
        )
      }
      this.explanation.equalsTo(b.explanation) &&
      this.explanationMedia.equalsTo(b.explanationMedia) &&
      this.correctOptionIds.contentEqualsOrEmpty(b.correctOptionIds)
    }
    InputPollTypeRegular.CONSTRUCTOR -> {
      require(this is InputPollTypeRegular && b is InputPollTypeRegular)
      if (COMPILE_CHECK) {
        InputPollTypeRegular(
          this.allowAddingOptions
        )
      }
      this.allowAddingOptions == b.allowAddingOptions
    }
    else -> {
      assertInputPollType_6b046268()
      throw unsupported(this)
    }
  }
}

@OptIn(ExperimentalContracts::class)
fun InternalLinkType?.equalsTo(other: InternalLinkType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    InternalLinkTypeChatSelection.CONSTRUCTOR,
    InternalLinkTypeNewChannelChat.CONSTRUCTOR,
    InternalLinkTypeNewGroupChat.CONSTRUCTOR,
    InternalLinkTypeNewPrivateChat.CONSTRUCTOR,
    InternalLinkTypeQrCodeAuthentication.CONSTRUCTOR,
    InternalLinkTypeRestorePurchases.CONSTRUCTOR,
    InternalLinkTypeSavedMessages.CONSTRUCTOR,
    InternalLinkTypeSearch.CONSTRUCTOR ->
      true // nothing to compare
    InternalLinkTypeAttachmentMenuBot.CONSTRUCTOR -> {
      require(this is InternalLinkTypeAttachmentMenuBot && b is InternalLinkTypeAttachmentMenuBot)
      if (COMPILE_CHECK) {
        InternalLinkTypeAttachmentMenuBot(
          this.targetChat,
          this.botUsername,
          this.url
        )
      }
      this.targetChat.equalsTo(b.targetChat) &&
      this.botUsername.equalsOrEmpty(b.botUsername) &&
      this.url.equalsOrEmpty(b.url)
    }
    InternalLinkTypeAuthenticationCode.CONSTRUCTOR -> {
      require(this is InternalLinkTypeAuthenticationCode && b is InternalLinkTypeAuthenticationCode)
      if (COMPILE_CHECK) {
        InternalLinkTypeAuthenticationCode(
          this.code
        )
      }
      this.code.equalsOrEmpty(b.code)
    }
    InternalLinkTypeBackground.CONSTRUCTOR -> {
      require(this is InternalLinkTypeBackground && b is InternalLinkTypeBackground)
      if (COMPILE_CHECK) {
        InternalLinkTypeBackground(
          this.backgroundName
        )
      }
      this.backgroundName.equalsOrEmpty(b.backgroundName)
    }
    InternalLinkTypeBotAddToChannel.CONSTRUCTOR -> {
      require(this is InternalLinkTypeBotAddToChannel && b is InternalLinkTypeBotAddToChannel)
      if (COMPILE_CHECK) {
        InternalLinkTypeBotAddToChannel(
          this.botUsername,
          this.administratorRights
        )
      }
      this.botUsername.equalsOrEmpty(b.botUsername) &&
      this.administratorRights.equalsTo(b.administratorRights)
    }
    InternalLinkTypeBotInvite.CONSTRUCTOR -> {
      require(this is InternalLinkTypeBotInvite && b is InternalLinkTypeBotInvite)
      if (COMPILE_CHECK) {
        InternalLinkTypeBotInvite(
          this.botUsername
        )
      }
      this.botUsername.equalsOrEmpty(b.botUsername)
    }
    InternalLinkTypeBotStart.CONSTRUCTOR -> {
      require(this is InternalLinkTypeBotStart && b is InternalLinkTypeBotStart)
      if (COMPILE_CHECK) {
        InternalLinkTypeBotStart(
          this.botUsername,
          this.startParameter,
          this.autostart
        )
      }
      this.autostart == b.autostart &&
      this.botUsername.equalsOrEmpty(b.botUsername) &&
      this.startParameter.equalsOrEmpty(b.startParameter)
    }
    InternalLinkTypeBotStartInGroup.CONSTRUCTOR -> {
      require(this is InternalLinkTypeBotStartInGroup && b is InternalLinkTypeBotStartInGroup)
      if (COMPILE_CHECK) {
        InternalLinkTypeBotStartInGroup(
          this.botUsername,
          this.startParameter,
          this.administratorRights
        )
      }
      this.botUsername.equalsOrEmpty(b.botUsername) &&
      this.startParameter.equalsOrEmpty(b.startParameter) &&
      this.administratorRights.equalsTo(b.administratorRights)
    }
    InternalLinkTypeBusinessChat.CONSTRUCTOR -> {
      require(this is InternalLinkTypeBusinessChat && b is InternalLinkTypeBusinessChat)
      if (COMPILE_CHECK) {
        InternalLinkTypeBusinessChat(
          this.linkName
        )
      }
      this.linkName.equalsOrEmpty(b.linkName)
    }
    InternalLinkTypeCallsPage.CONSTRUCTOR -> {
      require(this is InternalLinkTypeCallsPage && b is InternalLinkTypeCallsPage)
      if (COMPILE_CHECK) {
        InternalLinkTypeCallsPage(
          this.section
        )
      }
      this.section.equalsOrEmpty(b.section)
    }
    InternalLinkTypeChatAffiliateProgram.CONSTRUCTOR -> {
      require(this is InternalLinkTypeChatAffiliateProgram && b is InternalLinkTypeChatAffiliateProgram)
      if (COMPILE_CHECK) {
        InternalLinkTypeChatAffiliateProgram(
          this.username,
          this.referrer
        )
      }
      this.username.equalsOrEmpty(b.username) &&
      this.referrer.equalsOrEmpty(b.referrer)
    }
    InternalLinkTypeChatBoost.CONSTRUCTOR -> {
      require(this is InternalLinkTypeChatBoost && b is InternalLinkTypeChatBoost)
      if (COMPILE_CHECK) {
        InternalLinkTypeChatBoost(
          this.url
        )
      }
      this.url.equalsOrEmpty(b.url)
    }
    InternalLinkTypeChatFolderInvite.CONSTRUCTOR -> {
      require(this is InternalLinkTypeChatFolderInvite && b is InternalLinkTypeChatFolderInvite)
      if (COMPILE_CHECK) {
        InternalLinkTypeChatFolderInvite(
          this.inviteLink
        )
      }
      this.inviteLink.equalsOrEmpty(b.inviteLink)
    }
    InternalLinkTypeChatInvite.CONSTRUCTOR -> {
      require(this is InternalLinkTypeChatInvite && b is InternalLinkTypeChatInvite)
      if (COMPILE_CHECK) {
        InternalLinkTypeChatInvite(
          this.inviteLink
        )
      }
      this.inviteLink.equalsOrEmpty(b.inviteLink)
    }
    InternalLinkTypeContactsPage.CONSTRUCTOR -> {
      require(this is InternalLinkTypeContactsPage && b is InternalLinkTypeContactsPage)
      if (COMPILE_CHECK) {
        InternalLinkTypeContactsPage(
          this.section
        )
      }
      this.section.equalsOrEmpty(b.section)
    }
    InternalLinkTypeDirectMessagesChat.CONSTRUCTOR -> {
      require(this is InternalLinkTypeDirectMessagesChat && b is InternalLinkTypeDirectMessagesChat)
      if (COMPILE_CHECK) {
        InternalLinkTypeDirectMessagesChat(
          this.channelUsername
        )
      }
      this.channelUsername.equalsOrEmpty(b.channelUsername)
    }
    InternalLinkTypeGame.CONSTRUCTOR -> {
      require(this is InternalLinkTypeGame && b is InternalLinkTypeGame)
      if (COMPILE_CHECK) {
        InternalLinkTypeGame(
          this.botUsername,
          this.gameShortName
        )
      }
      this.botUsername.equalsOrEmpty(b.botUsername) &&
      this.gameShortName.equalsOrEmpty(b.gameShortName)
    }
    InternalLinkTypeGiftAuction.CONSTRUCTOR -> {
      require(this is InternalLinkTypeGiftAuction && b is InternalLinkTypeGiftAuction)
      if (COMPILE_CHECK) {
        InternalLinkTypeGiftAuction(
          this.auctionId
        )
      }
      this.auctionId.equalsOrEmpty(b.auctionId)
    }
    InternalLinkTypeGiftCollection.CONSTRUCTOR -> {
      require(this is InternalLinkTypeGiftCollection && b is InternalLinkTypeGiftCollection)
      if (COMPILE_CHECK) {
        InternalLinkTypeGiftCollection(
          this.giftOwnerUsername,
          this.collectionId
        )
      }
      this.collectionId == b.collectionId &&
      this.giftOwnerUsername.equalsOrEmpty(b.giftOwnerUsername)
    }
    InternalLinkTypeGroupCall.CONSTRUCTOR -> {
      require(this is InternalLinkTypeGroupCall && b is InternalLinkTypeGroupCall)
      if (COMPILE_CHECK) {
        InternalLinkTypeGroupCall(
          this.inviteLink
        )
      }
      this.inviteLink.equalsOrEmpty(b.inviteLink)
    }
    InternalLinkTypeInstantView.CONSTRUCTOR -> {
      require(this is InternalLinkTypeInstantView && b is InternalLinkTypeInstantView)
      if (COMPILE_CHECK) {
        InternalLinkTypeInstantView(
          this.url,
          this.fallbackUrl
        )
      }
      this.url.equalsOrEmpty(b.url) &&
      this.fallbackUrl.equalsOrEmpty(b.fallbackUrl)
    }
    InternalLinkTypeInvoice.CONSTRUCTOR -> {
      require(this is InternalLinkTypeInvoice && b is InternalLinkTypeInvoice)
      if (COMPILE_CHECK) {
        InternalLinkTypeInvoice(
          this.invoiceName
        )
      }
      this.invoiceName.equalsOrEmpty(b.invoiceName)
    }
    InternalLinkTypeLanguagePack.CONSTRUCTOR -> {
      require(this is InternalLinkTypeLanguagePack && b is InternalLinkTypeLanguagePack)
      if (COMPILE_CHECK) {
        InternalLinkTypeLanguagePack(
          this.languagePackId
        )
      }
      this.languagePackId.equalsOrEmpty(b.languagePackId)
    }
    InternalLinkTypeLiveStory.CONSTRUCTOR -> {
      require(this is InternalLinkTypeLiveStory && b is InternalLinkTypeLiveStory)
      if (COMPILE_CHECK) {
        InternalLinkTypeLiveStory(
          this.storyPosterUsername
        )
      }
      this.storyPosterUsername.equalsOrEmpty(b.storyPosterUsername)
    }
    InternalLinkTypeMainWebApp.CONSTRUCTOR -> {
      require(this is InternalLinkTypeMainWebApp && b is InternalLinkTypeMainWebApp)
      if (COMPILE_CHECK) {
        InternalLinkTypeMainWebApp(
          this.botUsername,
          this.startParameter,
          this.mode
        )
      }
      this.botUsername.equalsOrEmpty(b.botUsername) &&
      this.startParameter.equalsOrEmpty(b.startParameter) &&
      this.mode.equalsTo(b.mode)
    }
    InternalLinkTypeMessage.CONSTRUCTOR -> {
      require(this is InternalLinkTypeMessage && b is InternalLinkTypeMessage)
      if (COMPILE_CHECK) {
        InternalLinkTypeMessage(
          this.url
        )
      }
      this.url.equalsOrEmpty(b.url)
    }
    InternalLinkTypeMessageDraft.CONSTRUCTOR -> {
      require(this is InternalLinkTypeMessageDraft && b is InternalLinkTypeMessageDraft)
      if (COMPILE_CHECK) {
        InternalLinkTypeMessageDraft(
          this.text,
          this.containsLink
        )
      }
      this.containsLink == b.containsLink &&
      this.text.equalsTo(b.text)
    }
    InternalLinkTypeMyProfilePage.CONSTRUCTOR -> {
      require(this is InternalLinkTypeMyProfilePage && b is InternalLinkTypeMyProfilePage)
      if (COMPILE_CHECK) {
        InternalLinkTypeMyProfilePage(
          this.section
        )
      }
      this.section.equalsOrEmpty(b.section)
    }
    InternalLinkTypeNewStory.CONSTRUCTOR -> {
      require(this is InternalLinkTypeNewStory && b is InternalLinkTypeNewStory)
      if (COMPILE_CHECK) {
        InternalLinkTypeNewStory(
          this.contentType
        )
      }
      this.contentType.equalsTo(b.contentType)
    }
    InternalLinkTypeOauth.CONSTRUCTOR -> {
      require(this is InternalLinkTypeOauth && b is InternalLinkTypeOauth)
      if (COMPILE_CHECK) {
        InternalLinkTypeOauth(
          this.url
        )
      }
      this.url.equalsOrEmpty(b.url)
    }
    InternalLinkTypePassportDataRequest.CONSTRUCTOR -> {
      require(this is InternalLinkTypePassportDataRequest && b is InternalLinkTypePassportDataRequest)
      if (COMPILE_CHECK) {
        InternalLinkTypePassportDataRequest(
          this.botUserId,
          this.scope,
          this.publicKey,
          this.nonce,
          this.callbackUrl
        )
      }
      this.botUserId == b.botUserId &&
      this.scope.equalsOrEmpty(b.scope) &&
      this.publicKey.equalsOrEmpty(b.publicKey) &&
      this.nonce.equalsOrEmpty(b.nonce) &&
      this.callbackUrl.equalsOrEmpty(b.callbackUrl)
    }
    InternalLinkTypePhoneNumberConfirmation.CONSTRUCTOR -> {
      require(this is InternalLinkTypePhoneNumberConfirmation && b is InternalLinkTypePhoneNumberConfirmation)
      if (COMPILE_CHECK) {
        InternalLinkTypePhoneNumberConfirmation(
          this.hash,
          this.phoneNumber
        )
      }
      this.hash.equalsOrEmpty(b.hash) &&
      this.phoneNumber.equalsOrEmpty(b.phoneNumber)
    }
    InternalLinkTypePremiumFeaturesPage.CONSTRUCTOR -> {
      require(this is InternalLinkTypePremiumFeaturesPage && b is InternalLinkTypePremiumFeaturesPage)
      if (COMPILE_CHECK) {
        InternalLinkTypePremiumFeaturesPage(
          this.referrer
        )
      }
      this.referrer.equalsOrEmpty(b.referrer)
    }
    InternalLinkTypePremiumGiftCode.CONSTRUCTOR -> {
      require(this is InternalLinkTypePremiumGiftCode && b is InternalLinkTypePremiumGiftCode)
      if (COMPILE_CHECK) {
        InternalLinkTypePremiumGiftCode(
          this.code
        )
      }
      this.code.equalsOrEmpty(b.code)
    }
    InternalLinkTypePremiumGiftPurchase.CONSTRUCTOR -> {
      require(this is InternalLinkTypePremiumGiftPurchase && b is InternalLinkTypePremiumGiftPurchase)
      if (COMPILE_CHECK) {
        InternalLinkTypePremiumGiftPurchase(
          this.referrer
        )
      }
      this.referrer.equalsOrEmpty(b.referrer)
    }
    InternalLinkTypeProxy.CONSTRUCTOR -> {
      require(this is InternalLinkTypeProxy && b is InternalLinkTypeProxy)
      if (COMPILE_CHECK) {
        InternalLinkTypeProxy(
          this.proxy
        )
      }
      this.proxy.equalsTo(b.proxy)
    }
    InternalLinkTypePublicChat.CONSTRUCTOR -> {
      require(this is InternalLinkTypePublicChat && b is InternalLinkTypePublicChat)
      if (COMPILE_CHECK) {
        InternalLinkTypePublicChat(
          this.chatUsername,
          this.draftText,
          this.openProfile,
          this.unpaidMessagesToken
        )
      }
      this.openProfile == b.openProfile &&
      this.chatUsername.equalsOrEmpty(b.chatUsername) &&
      this.draftText.equalsOrEmpty(b.draftText) &&
      this.unpaidMessagesToken.equalsOrEmpty(b.unpaidMessagesToken)
    }
    InternalLinkTypeRequestManagedBot.CONSTRUCTOR -> {
      require(this is InternalLinkTypeRequestManagedBot && b is InternalLinkTypeRequestManagedBot)
      if (COMPILE_CHECK) {
        InternalLinkTypeRequestManagedBot(
          this.managerBotUsername,
          this.suggestedBotUsername,
          this.suggestedBotName
        )
      }
      this.managerBotUsername.equalsOrEmpty(b.managerBotUsername) &&
      this.suggestedBotUsername.equalsOrEmpty(b.suggestedBotUsername) &&
      this.suggestedBotName.equalsOrEmpty(b.suggestedBotName)
    }
    InternalLinkTypeSettings.CONSTRUCTOR -> {
      require(this is InternalLinkTypeSettings && b is InternalLinkTypeSettings)
      if (COMPILE_CHECK) {
        InternalLinkTypeSettings(
          this.section
        )
      }
      this.section.equalsTo(b.section)
    }
    InternalLinkTypeStarPurchase.CONSTRUCTOR -> {
      require(this is InternalLinkTypeStarPurchase && b is InternalLinkTypeStarPurchase)
      if (COMPILE_CHECK) {
        InternalLinkTypeStarPurchase(
          this.starCount,
          this.purpose
        )
      }
      this.starCount == b.starCount &&
      this.purpose.equalsOrEmpty(b.purpose)
    }
    InternalLinkTypeStickerSet.CONSTRUCTOR -> {
      require(this is InternalLinkTypeStickerSet && b is InternalLinkTypeStickerSet)
      if (COMPILE_CHECK) {
        InternalLinkTypeStickerSet(
          this.stickerSetName,
          this.expectCustomEmoji
        )
      }
      this.expectCustomEmoji == b.expectCustomEmoji &&
      this.stickerSetName.equalsOrEmpty(b.stickerSetName)
    }
    InternalLinkTypeStory.CONSTRUCTOR -> {
      require(this is InternalLinkTypeStory && b is InternalLinkTypeStory)
      if (COMPILE_CHECK) {
        InternalLinkTypeStory(
          this.storyPosterUsername,
          this.storyId
        )
      }
      this.storyId == b.storyId &&
      this.storyPosterUsername.equalsOrEmpty(b.storyPosterUsername)
    }
    InternalLinkTypeStoryAlbum.CONSTRUCTOR -> {
      require(this is InternalLinkTypeStoryAlbum && b is InternalLinkTypeStoryAlbum)
      if (COMPILE_CHECK) {
        InternalLinkTypeStoryAlbum(
          this.storyAlbumOwnerUsername,
          this.storyAlbumId
        )
      }
      this.storyAlbumId == b.storyAlbumId &&
      this.storyAlbumOwnerUsername.equalsOrEmpty(b.storyAlbumOwnerUsername)
    }
    InternalLinkTypeTextCompositionStyle.CONSTRUCTOR -> {
      require(this is InternalLinkTypeTextCompositionStyle && b is InternalLinkTypeTextCompositionStyle)
      if (COMPILE_CHECK) {
        InternalLinkTypeTextCompositionStyle(
          this.styleName
        )
      }
      this.styleName.equalsOrEmpty(b.styleName)
    }
    InternalLinkTypeTheme.CONSTRUCTOR -> {
      require(this is InternalLinkTypeTheme && b is InternalLinkTypeTheme)
      if (COMPILE_CHECK) {
        InternalLinkTypeTheme(
          this.themeName
        )
      }
      this.themeName.equalsOrEmpty(b.themeName)
    }
    InternalLinkTypeTonConnect.CONSTRUCTOR -> {
      require(this is InternalLinkTypeTonConnect && b is InternalLinkTypeTonConnect)
      if (COMPILE_CHECK) {
        InternalLinkTypeTonConnect(
          this.version,
          this.dappClientId,
          this.connectRequest,
          this.returnStrategy,
          this.rpcRequest,
          this.traceId
        )
      }
      this.version == b.version &&
      this.dappClientId.equalsOrEmpty(b.dappClientId) &&
      this.connectRequest.equalsTo(b.connectRequest) &&
      this.returnStrategy.equalsOrEmpty(b.returnStrategy) &&
      this.rpcRequest.equalsOrEmpty(b.rpcRequest) &&
      this.traceId.equalsOrEmpty(b.traceId)
    }
    InternalLinkTypeTonWalletTransfer.CONSTRUCTOR -> {
      require(this is InternalLinkTypeTonWalletTransfer && b is InternalLinkTypeTonWalletTransfer)
      if (COMPILE_CHECK) {
        InternalLinkTypeTonWalletTransfer(
          this.receiver,
          this.gramAmount
        )
      }
      this.gramAmount == b.gramAmount &&
      this.receiver.equalsTo(b.receiver)
    }
    InternalLinkTypeUnknownDeepLink.CONSTRUCTOR -> {
      require(this is InternalLinkTypeUnknownDeepLink && b is InternalLinkTypeUnknownDeepLink)
      if (COMPILE_CHECK) {
        InternalLinkTypeUnknownDeepLink(
          this.link
        )
      }
      this.link.equalsOrEmpty(b.link)
    }
    InternalLinkTypeUpgradedGift.CONSTRUCTOR -> {
      require(this is InternalLinkTypeUpgradedGift && b is InternalLinkTypeUpgradedGift)
      if (COMPILE_CHECK) {
        InternalLinkTypeUpgradedGift(
          this.name
        )
      }
      this.name.equalsOrEmpty(b.name)
    }
    InternalLinkTypeUserPhoneNumber.CONSTRUCTOR -> {
      require(this is InternalLinkTypeUserPhoneNumber && b is InternalLinkTypeUserPhoneNumber)
      if (COMPILE_CHECK) {
        InternalLinkTypeUserPhoneNumber(
          this.phoneNumber,
          this.draftText,
          this.openProfile,
          this.unpaidMessagesToken
        )
      }
      this.openProfile == b.openProfile &&
      this.phoneNumber.equalsOrEmpty(b.phoneNumber) &&
      this.draftText.equalsOrEmpty(b.draftText) &&
      this.unpaidMessagesToken.equalsOrEmpty(b.unpaidMessagesToken)
    }
    InternalLinkTypeUserToken.CONSTRUCTOR -> {
      require(this is InternalLinkTypeUserToken && b is InternalLinkTypeUserToken)
      if (COMPILE_CHECK) {
        InternalLinkTypeUserToken(
          this.token,
          this.unpaidMessagesToken
        )
      }
      this.token.equalsOrEmpty(b.token) &&
      this.unpaidMessagesToken.equalsOrEmpty(b.unpaidMessagesToken)
    }
    InternalLinkTypeVideoChat.CONSTRUCTOR -> {
      require(this is InternalLinkTypeVideoChat && b is InternalLinkTypeVideoChat)
      if (COMPILE_CHECK) {
        InternalLinkTypeVideoChat(
          this.chatUsername,
          this.inviteHash,
          this.isLiveStream
        )
      }
      this.isLiveStream == b.isLiveStream &&
      this.chatUsername.equalsOrEmpty(b.chatUsername) &&
      this.inviteHash.equalsOrEmpty(b.inviteHash)
    }
    InternalLinkTypeWebApp.CONSTRUCTOR -> {
      require(this is InternalLinkTypeWebApp && b is InternalLinkTypeWebApp)
      if (COMPILE_CHECK) {
        InternalLinkTypeWebApp(
          this.botUsername,
          this.webAppShortName,
          this.startParameter,
          this.mode
        )
      }
      this.botUsername.equalsOrEmpty(b.botUsername) &&
      this.webAppShortName.equalsOrEmpty(b.webAppShortName) &&
      this.startParameter.equalsOrEmpty(b.startParameter) &&
      this.mode.equalsTo(b.mode)
    }
    else -> {
      assertInternalLinkType_166bd314()
      throw unsupported(this)
    }
  }
}

fun InviteLinkChatType?.equalsTo(other: InviteLinkChatType?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    InviteLinkChatTypeBasicGroup.CONSTRUCTOR,
    InviteLinkChatTypeChannel.CONSTRUCTOR,
    InviteLinkChatTypeSupergroup.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertInviteLinkChatType_5c8a8927()
      throw unsupported(this)
    }
  }
}

fun KeyboardButtonType?.equalsTo(other: KeyboardButtonType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    KeyboardButtonTypeRequestLocation.CONSTRUCTOR,
    KeyboardButtonTypeRequestPhoneNumber.CONSTRUCTOR,
    KeyboardButtonTypeText.CONSTRUCTOR ->
      true // nothing to compare
    KeyboardButtonTypeRequestChat.CONSTRUCTOR -> {
      require(this is KeyboardButtonTypeRequestChat && b is KeyboardButtonTypeRequestChat)
      if (COMPILE_CHECK) {
        KeyboardButtonTypeRequestChat(
          this.id,
          this.chatIsChannel,
          this.restrictChatIsForum,
          this.chatIsForum,
          this.restrictChatHasUsername,
          this.chatHasUsername,
          this.chatIsCreated,
          this.userAdministratorRights,
          this.botAdministratorRights,
          this.botIsMember,
          this.requestTitle,
          this.requestUsername,
          this.requestPhoto
        )
      }
      this.id == b.id &&
      this.chatIsChannel == b.chatIsChannel &&
      this.restrictChatIsForum == b.restrictChatIsForum &&
      this.chatIsForum == b.chatIsForum &&
      this.restrictChatHasUsername == b.restrictChatHasUsername &&
      this.chatHasUsername == b.chatHasUsername &&
      this.chatIsCreated == b.chatIsCreated &&
      this.botIsMember == b.botIsMember &&
      this.requestTitle == b.requestTitle &&
      this.requestUsername == b.requestUsername &&
      this.requestPhoto == b.requestPhoto &&
      this.userAdministratorRights.equalsTo(b.userAdministratorRights) &&
      this.botAdministratorRights.equalsTo(b.botAdministratorRights)
    }
    KeyboardButtonTypeRequestManagedBot.CONSTRUCTOR -> {
      require(this is KeyboardButtonTypeRequestManagedBot && b is KeyboardButtonTypeRequestManagedBot)
      if (COMPILE_CHECK) {
        KeyboardButtonTypeRequestManagedBot(
          this.id,
          this.suggestedName,
          this.suggestedUsername
        )
      }
      this.id == b.id &&
      this.suggestedName.equalsOrEmpty(b.suggestedName) &&
      this.suggestedUsername.equalsOrEmpty(b.suggestedUsername)
    }
    KeyboardButtonTypeRequestPoll.CONSTRUCTOR -> {
      require(this is KeyboardButtonTypeRequestPoll && b is KeyboardButtonTypeRequestPoll)
      if (COMPILE_CHECK) {
        KeyboardButtonTypeRequestPoll(
          this.forceRegular,
          this.forceQuiz
        )
      }
      this.forceRegular == b.forceRegular &&
      this.forceQuiz == b.forceQuiz
    }
    KeyboardButtonTypeRequestUsers.CONSTRUCTOR -> {
      require(this is KeyboardButtonTypeRequestUsers && b is KeyboardButtonTypeRequestUsers)
      if (COMPILE_CHECK) {
        KeyboardButtonTypeRequestUsers(
          this.id,
          this.restrictUserIsBot,
          this.userIsBot,
          this.restrictUserIsPremium,
          this.userIsPremium,
          this.maxQuantity,
          this.requestName,
          this.requestUsername,
          this.requestPhoto
        )
      }
      this.id == b.id &&
      this.restrictUserIsBot == b.restrictUserIsBot &&
      this.userIsBot == b.userIsBot &&
      this.restrictUserIsPremium == b.restrictUserIsPremium &&
      this.userIsPremium == b.userIsPremium &&
      this.maxQuantity == b.maxQuantity &&
      this.requestName == b.requestName &&
      this.requestUsername == b.requestUsername &&
      this.requestPhoto == b.requestPhoto
    }
    KeyboardButtonTypeWebApp.CONSTRUCTOR -> {
      require(this is KeyboardButtonTypeWebApp && b is KeyboardButtonTypeWebApp)
      if (COMPILE_CHECK) {
        KeyboardButtonTypeWebApp(
          this.url
        )
      }
      this.url.equalsOrEmpty(b.url)
    }
    else -> {
      assertKeyboardButtonType_6c566ba1()
      throw unsupported(this)
    }
  }
}

fun LinkPreviewAlbumMedia?.equalsTo(other: LinkPreviewAlbumMedia?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    LinkPreviewAlbumMediaPhoto.CONSTRUCTOR -> {
      require(this is LinkPreviewAlbumMediaPhoto && b is LinkPreviewAlbumMediaPhoto)
      if (COMPILE_CHECK) {
        LinkPreviewAlbumMediaPhoto(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewAlbumMediaVideo.CONSTRUCTOR -> {
      require(this is LinkPreviewAlbumMediaVideo && b is LinkPreviewAlbumMediaVideo)
      if (COMPILE_CHECK) {
        LinkPreviewAlbumMediaVideo(
          this.video
        )
      }
      this.video.equalsTo(b.video)
    }
    else -> {
      assertLinkPreviewAlbumMedia_8c33c943()
      throw unsupported(this)
    }
  }
}

fun Array<LinkPreviewAlbumMedia>?.equalsTo(other: Array<LinkPreviewAlbumMedia>?): Boolean = 
  this.contentEqualsOrEmpty(other, LinkPreviewAlbumMedia::equalsTo)
fun LinkPreviewType?.equalsTo(other: LinkPreviewType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    LinkPreviewTypeBotInvite.CONSTRUCTOR,
    LinkPreviewTypeGroupCall.CONSTRUCTOR,
    LinkPreviewTypeInvoice.CONSTRUCTOR,
    LinkPreviewTypeMessage.CONSTRUCTOR,
    LinkPreviewTypePremiumGiftCode.CONSTRUCTOR,
    LinkPreviewTypeRequestManagedBot.CONSTRUCTOR,
    LinkPreviewTypeShareableChatFolder.CONSTRUCTOR,
    LinkPreviewTypeUnsupported.CONSTRUCTOR ->
      true // nothing to compare
    LinkPreviewTypeAlbum.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeAlbum && b is LinkPreviewTypeAlbum)
      if (COMPILE_CHECK) {
        LinkPreviewTypeAlbum(
          this.media,
          this.caption
        )
      }
      this.media.equalsTo(b.media) &&
      this.caption.equalsOrEmpty(b.caption)
    }
    LinkPreviewTypeAnimation.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeAnimation && b is LinkPreviewTypeAnimation)
      if (COMPILE_CHECK) {
        LinkPreviewTypeAnimation(
          this.animation
        )
      }
      this.animation.equalsTo(b.animation)
    }
    LinkPreviewTypeApp.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeApp && b is LinkPreviewTypeApp)
      if (COMPILE_CHECK) {
        LinkPreviewTypeApp(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeArticle.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeArticle && b is LinkPreviewTypeArticle)
      if (COMPILE_CHECK) {
        LinkPreviewTypeArticle(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeAudio.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeAudio && b is LinkPreviewTypeAudio)
      if (COMPILE_CHECK) {
        LinkPreviewTypeAudio(
          this.audio
        )
      }
      this.audio.equalsTo(b.audio)
    }
    LinkPreviewTypeBackground.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeBackground && b is LinkPreviewTypeBackground)
      if (COMPILE_CHECK) {
        LinkPreviewTypeBackground(
          this.document,
          this.backgroundType
        )
      }
      this.document.equalsTo(b.document) &&
      this.backgroundType.equalsTo(b.backgroundType)
    }
    LinkPreviewTypeChannelBoost.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeChannelBoost && b is LinkPreviewTypeChannelBoost)
      if (COMPILE_CHECK) {
        LinkPreviewTypeChannelBoost(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeChat.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeChat && b is LinkPreviewTypeChat)
      if (COMPILE_CHECK) {
        LinkPreviewTypeChat(
          this.type,
          this.photo,
          this.createsJoinRequest
        )
      }
      this.createsJoinRequest == b.createsJoinRequest &&
      this.type.equalsTo(b.type) &&
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeDirectMessagesChat.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeDirectMessagesChat && b is LinkPreviewTypeDirectMessagesChat)
      if (COMPILE_CHECK) {
        LinkPreviewTypeDirectMessagesChat(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeDocument.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeDocument && b is LinkPreviewTypeDocument)
      if (COMPILE_CHECK) {
        LinkPreviewTypeDocument(
          this.document
        )
      }
      this.document.equalsTo(b.document)
    }
    LinkPreviewTypeEmbeddedAnimationPlayer.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeEmbeddedAnimationPlayer && b is LinkPreviewTypeEmbeddedAnimationPlayer)
      if (COMPILE_CHECK) {
        LinkPreviewTypeEmbeddedAnimationPlayer(
          this.url,
          this.animation,
          this.thumbnail,
          this.duration,
          this.width,
          this.height
        )
      }
      this.duration == b.duration &&
      this.width == b.width &&
      this.height == b.height &&
      this.url.equalsOrEmpty(b.url) &&
      this.animation.equalsTo(b.animation) &&
      this.thumbnail.equalsTo(b.thumbnail)
    }
    LinkPreviewTypeEmbeddedAudioPlayer.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeEmbeddedAudioPlayer && b is LinkPreviewTypeEmbeddedAudioPlayer)
      if (COMPILE_CHECK) {
        LinkPreviewTypeEmbeddedAudioPlayer(
          this.url,
          this.audio,
          this.thumbnail,
          this.duration,
          this.width,
          this.height
        )
      }
      this.duration == b.duration &&
      this.width == b.width &&
      this.height == b.height &&
      this.url.equalsOrEmpty(b.url) &&
      this.audio.equalsTo(b.audio) &&
      this.thumbnail.equalsTo(b.thumbnail)
    }
    LinkPreviewTypeEmbeddedVideoPlayer.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeEmbeddedVideoPlayer && b is LinkPreviewTypeEmbeddedVideoPlayer)
      if (COMPILE_CHECK) {
        LinkPreviewTypeEmbeddedVideoPlayer(
          this.url,
          this.video,
          this.thumbnail,
          this.duration,
          this.width,
          this.height
        )
      }
      this.duration == b.duration &&
      this.width == b.width &&
      this.height == b.height &&
      this.url.equalsOrEmpty(b.url) &&
      this.video.equalsTo(b.video) &&
      this.thumbnail.equalsTo(b.thumbnail)
    }
    LinkPreviewTypeExternalAudio.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeExternalAudio && b is LinkPreviewTypeExternalAudio)
      if (COMPILE_CHECK) {
        LinkPreviewTypeExternalAudio(
          this.url,
          this.mimeType,
          this.duration
        )
      }
      this.duration == b.duration &&
      this.url.equalsOrEmpty(b.url) &&
      this.mimeType.equalsOrEmpty(b.mimeType)
    }
    LinkPreviewTypeExternalVideo.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeExternalVideo && b is LinkPreviewTypeExternalVideo)
      if (COMPILE_CHECK) {
        LinkPreviewTypeExternalVideo(
          this.url,
          this.mimeType,
          this.width,
          this.height,
          this.duration
        )
      }
      this.width == b.width &&
      this.height == b.height &&
      this.duration == b.duration &&
      this.url.equalsOrEmpty(b.url) &&
      this.mimeType.equalsOrEmpty(b.mimeType)
    }
    LinkPreviewTypeGiftAuction.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeGiftAuction && b is LinkPreviewTypeGiftAuction)
      if (COMPILE_CHECK) {
        LinkPreviewTypeGiftAuction(
          this.gift,
          this.auctionEndDate
        )
      }
      this.auctionEndDate == b.auctionEndDate &&
      this.gift.equalsTo(b.gift)
    }
    LinkPreviewTypeGiftCollection.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeGiftCollection && b is LinkPreviewTypeGiftCollection)
      if (COMPILE_CHECK) {
        LinkPreviewTypeGiftCollection(
          this.icons
        )
      }
      this.icons.equalsTo(b.icons)
    }
    LinkPreviewTypeLiveStory.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeLiveStory && b is LinkPreviewTypeLiveStory)
      if (COMPILE_CHECK) {
        LinkPreviewTypeLiveStory(
          this.storyPosterChatId,
          this.storyId
        )
      }
      this.storyPosterChatId == b.storyPosterChatId &&
      this.storyId == b.storyId
    }
    LinkPreviewTypePhoto.CONSTRUCTOR -> {
      require(this is LinkPreviewTypePhoto && b is LinkPreviewTypePhoto)
      if (COMPILE_CHECK) {
        LinkPreviewTypePhoto(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeSticker.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeSticker && b is LinkPreviewTypeSticker)
      if (COMPILE_CHECK) {
        LinkPreviewTypeSticker(
          this.sticker
        )
      }
      this.sticker.equalsTo(b.sticker)
    }
    LinkPreviewTypeStickerSet.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeStickerSet && b is LinkPreviewTypeStickerSet)
      if (COMPILE_CHECK) {
        LinkPreviewTypeStickerSet(
          this.stickers
        )
      }
      this.stickers.equalsTo(b.stickers)
    }
    LinkPreviewTypeStory.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeStory && b is LinkPreviewTypeStory)
      if (COMPILE_CHECK) {
        LinkPreviewTypeStory(
          this.storyPosterChatId,
          this.storyId
        )
      }
      this.storyPosterChatId == b.storyPosterChatId &&
      this.storyId == b.storyId
    }
    LinkPreviewTypeStoryAlbum.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeStoryAlbum && b is LinkPreviewTypeStoryAlbum)
      if (COMPILE_CHECK) {
        LinkPreviewTypeStoryAlbum(
          this.photoIcon,
          this.videoIcon
        )
      }
      this.photoIcon.equalsTo(b.photoIcon) &&
      this.videoIcon.equalsTo(b.videoIcon)
    }
    LinkPreviewTypeSupergroupBoost.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeSupergroupBoost && b is LinkPreviewTypeSupergroupBoost)
      if (COMPILE_CHECK) {
        LinkPreviewTypeSupergroupBoost(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeTextCompositionStyle.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeTextCompositionStyle && b is LinkPreviewTypeTextCompositionStyle)
      if (COMPILE_CHECK) {
        LinkPreviewTypeTextCompositionStyle(
          this.customEmojiId
        )
      }
      this.customEmojiId == b.customEmojiId
    }
    LinkPreviewTypeTheme.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeTheme && b is LinkPreviewTypeTheme)
      if (COMPILE_CHECK) {
        LinkPreviewTypeTheme(
          this.documents,
          this.settings
        )
      }
      this.documents.equalsTo(b.documents) &&
      this.settings.equalsTo(b.settings)
    }
    LinkPreviewTypeUpgradedGift.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeUpgradedGift && b is LinkPreviewTypeUpgradedGift)
      if (COMPILE_CHECK) {
        LinkPreviewTypeUpgradedGift(
          this.gift
        )
      }
      this.gift.equalsTo(b.gift)
    }
    LinkPreviewTypeUser.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeUser && b is LinkPreviewTypeUser)
      if (COMPILE_CHECK) {
        LinkPreviewTypeUser(
          this.photo,
          this.isBot
        )
      }
      this.isBot == b.isBot &&
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeVideo.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeVideo && b is LinkPreviewTypeVideo)
      if (COMPILE_CHECK) {
        LinkPreviewTypeVideo(
          this.video,
          this.cover,
          this.startTimestamp
        )
      }
      this.startTimestamp == b.startTimestamp &&
      this.video.equalsTo(b.video) &&
      this.cover.equalsTo(b.cover)
    }
    LinkPreviewTypeVideoChat.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeVideoChat && b is LinkPreviewTypeVideoChat)
      if (COMPILE_CHECK) {
        LinkPreviewTypeVideoChat(
          this.photo,
          this.isLiveStream,
          this.joinsAsSpeaker
        )
      }
      this.isLiveStream == b.isLiveStream &&
      this.joinsAsSpeaker == b.joinsAsSpeaker &&
      this.photo.equalsTo(b.photo)
    }
    LinkPreviewTypeVideoNote.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeVideoNote && b is LinkPreviewTypeVideoNote)
      if (COMPILE_CHECK) {
        LinkPreviewTypeVideoNote(
          this.videoNote
        )
      }
      this.videoNote.equalsTo(b.videoNote)
    }
    LinkPreviewTypeVoiceNote.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeVoiceNote && b is LinkPreviewTypeVoiceNote)
      if (COMPILE_CHECK) {
        LinkPreviewTypeVoiceNote(
          this.voiceNote
        )
      }
      this.voiceNote.equalsTo(b.voiceNote)
    }
    LinkPreviewTypeWebApp.CONSTRUCTOR -> {
      require(this is LinkPreviewTypeWebApp && b is LinkPreviewTypeWebApp)
      if (COMPILE_CHECK) {
        LinkPreviewTypeWebApp(
          this.photo
        )
      }
      this.photo.equalsTo(b.photo)
    }
    else -> {
      assertLinkPreviewType_821de27a()
      throw unsupported(this)
    }
  }
}

fun MaskPoint?.equalsTo(other: MaskPoint?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    MaskPointChin.CONSTRUCTOR,
    MaskPointEyes.CONSTRUCTOR,
    MaskPointForehead.CONSTRUCTOR,
    MaskPointMouth.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertMaskPoint_40914d4e()
      throw unsupported(this)
    }
  }
}

fun MessageReplyTo?.equalsTo(other: MessageReplyTo?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    MessageReplyToMessage.CONSTRUCTOR -> {
      require(this is MessageReplyToMessage && b is MessageReplyToMessage)
      if (COMPILE_CHECK) {
        MessageReplyToMessage(
          this.chatId,
          this.messageId,
          this.quote,
          this.checklistTaskId,
          this.pollOptionId,
          this.origin,
          this.originSendDate,
          this.content
        )
      }
      this.chatId == b.chatId &&
      this.messageId == b.messageId &&
      this.checklistTaskId == b.checklistTaskId &&
      this.pollOptionId.equalsOrEmpty(b.pollOptionId)
      // ignored: this.quote.equalsTo(b.quote)
      // ignored: this.origin.equalsTo(b.origin)
      // ignored: this.originSendDate == b.originSendDate
      // ignored: this.content.equalsTo(b.content)
    }
    MessageReplyToStory.CONSTRUCTOR -> {
      require(this is MessageReplyToStory && b is MessageReplyToStory)
      if (COMPILE_CHECK) {
        MessageReplyToStory(
          this.storyPosterChatId,
          this.storyId
        )
      }
      this.storyPosterChatId == b.storyPosterChatId &&
      this.storyId == b.storyId
    }
    else -> {
      assertMessageReplyTo_699c5345()
      throw unsupported(this)
    }
  }
}

fun MessageSelfDestructType?.equalsTo(other: MessageSelfDestructType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    MessageSelfDestructTypeImmediately.CONSTRUCTOR ->
      true // nothing to compare
    MessageSelfDestructTypeTimer.CONSTRUCTOR -> {
      require(this is MessageSelfDestructTypeTimer && b is MessageSelfDestructTypeTimer)
      if (COMPILE_CHECK) {
        MessageSelfDestructTypeTimer(
          this.selfDestructTime
        )
      }
      this.selfDestructTime == b.selfDestructTime
    }
    else -> {
      assertMessageSelfDestructType_58882d8c()
      throw unsupported(this)
    }
  }
}

fun MessageSender?.equalsTo(other: MessageSender?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    MessageSenderChat.CONSTRUCTOR -> {
      require(this is MessageSenderChat && b is MessageSenderChat)
      if (COMPILE_CHECK) {
        MessageSenderChat(
          this.chatId
        )
      }
      this.chatId == b.chatId
    }
    MessageSenderUser.CONSTRUCTOR -> {
      require(this is MessageSenderUser && b is MessageSenderUser)
      if (COMPILE_CHECK) {
        MessageSenderUser(
          this.userId
        )
      }
      this.userId == b.userId
    }
    else -> {
      assertMessageSender_439d4c9c()
      throw unsupported(this)
    }
  }
}

fun Array<MessageSender>?.equalsTo(other: Array<MessageSender>?): Boolean = 
  this.contentEqualsOrEmpty(other, MessageSender::equalsTo)
fun MessageTopic?.equalsTo(other: MessageTopic?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    MessageTopicDirectMessages.CONSTRUCTOR -> {
      require(this is MessageTopicDirectMessages && b is MessageTopicDirectMessages)
      if (COMPILE_CHECK) {
        MessageTopicDirectMessages(
          this.directMessagesChatTopicId
        )
      }
      this.directMessagesChatTopicId == b.directMessagesChatTopicId
    }
    MessageTopicForum.CONSTRUCTOR -> {
      require(this is MessageTopicForum && b is MessageTopicForum)
      if (COMPILE_CHECK) {
        MessageTopicForum(
          this.forumTopicId
        )
      }
      this.forumTopicId == b.forumTopicId
    }
    MessageTopicSavedMessages.CONSTRUCTOR -> {
      require(this is MessageTopicSavedMessages && b is MessageTopicSavedMessages)
      if (COMPILE_CHECK) {
        MessageTopicSavedMessages(
          this.savedMessagesTopicId
        )
      }
      this.savedMessagesTopicId == b.savedMessagesTopicId
    }
    MessageTopicThread.CONSTRUCTOR -> {
      require(this is MessageTopicThread && b is MessageTopicThread)
      if (COMPILE_CHECK) {
        MessageTopicThread(
          this.messageThreadId
        )
      }
      this.messageThreadId == b.messageThreadId
    }
    else -> {
      assertMessageTopic_98b4a9a3()
      throw unsupported(this)
    }
  }
}

fun OptionValue?.equalsTo(other: OptionValue?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    OptionValueEmpty.CONSTRUCTOR ->
      true // nothing to compare
    OptionValueBoolean.CONSTRUCTOR -> {
      require(this is OptionValueBoolean && b is OptionValueBoolean)
      if (COMPILE_CHECK) {
        OptionValueBoolean(
          this.value
        )
      }
      this.value == b.value
    }
    OptionValueInteger.CONSTRUCTOR -> {
      require(this is OptionValueInteger && b is OptionValueInteger)
      if (COMPILE_CHECK) {
        OptionValueInteger(
          this.value
        )
      }
      this.value == b.value
    }
    OptionValueString.CONSTRUCTOR -> {
      require(this is OptionValueString && b is OptionValueString)
      if (COMPILE_CHECK) {
        OptionValueString(
          this.value
        )
      }
      this.value.equalsOrEmpty(b.value)
    }
    else -> {
      assertOptionValue_710db1a4()
      throw unsupported(this)
    }
  }
}

fun PageBlock?.equalsTo(other: PageBlock?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    PageBlockDivider.CONSTRUCTOR,
    PageBlockUnsupported.CONSTRUCTOR ->
      true // nothing to compare
    PageBlockAnchor.CONSTRUCTOR -> {
      require(this is PageBlockAnchor && b is PageBlockAnchor)
      if (COMPILE_CHECK) {
        PageBlockAnchor(
          this.name
        )
      }
      this.name.equalsOrEmpty(b.name)
    }
    PageBlockAnimation.CONSTRUCTOR -> {
      require(this is PageBlockAnimation && b is PageBlockAnimation)
      if (COMPILE_CHECK) {
        PageBlockAnimation(
          this.animation,
          this.caption,
          this.needAutoplay,
          this.hasSpoiler
        )
      }
      this.needAutoplay == b.needAutoplay &&
      this.hasSpoiler == b.hasSpoiler &&
      this.animation.equalsTo(b.animation) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockAudio.CONSTRUCTOR -> {
      require(this is PageBlockAudio && b is PageBlockAudio)
      if (COMPILE_CHECK) {
        PageBlockAudio(
          this.audio,
          this.caption
        )
      }
      this.audio.equalsTo(b.audio) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockAuthorDate.CONSTRUCTOR -> {
      require(this is PageBlockAuthorDate && b is PageBlockAuthorDate)
      if (COMPILE_CHECK) {
        PageBlockAuthorDate(
          this.author,
          this.publishDate
        )
      }
      this.publishDate == b.publishDate &&
      this.author.equalsTo(b.author)
    }
    PageBlockBlockQuote.CONSTRUCTOR -> {
      require(this is PageBlockBlockQuote && b is PageBlockBlockQuote)
      if (COMPILE_CHECK) {
        PageBlockBlockQuote(
          this.blocks,
          this.credit
        )
      }
      this.blocks.equalsTo(b.blocks) &&
      this.credit.equalsTo(b.credit)
    }
    PageBlockButtonRow.CONSTRUCTOR -> {
      require(this is PageBlockButtonRow && b is PageBlockButtonRow)
      if (COMPILE_CHECK) {
        PageBlockButtonRow(
          this.buttons,
          this.align
        )
      }
      this.buttons.equalsTo(b.buttons) &&
      this.align.equalsTo(b.align)
    }
    PageBlockChatLink.CONSTRUCTOR -> {
      require(this is PageBlockChatLink && b is PageBlockChatLink)
      if (COMPILE_CHECK) {
        PageBlockChatLink(
          this.title,
          this.photo,
          this.accentColorId,
          this.username
        )
      }
      this.accentColorId == b.accentColorId &&
      this.title.equalsOrEmpty(b.title) &&
      this.photo.equalsTo(b.photo) &&
      this.username.equalsOrEmpty(b.username)
    }
    PageBlockCollage.CONSTRUCTOR -> {
      require(this is PageBlockCollage && b is PageBlockCollage)
      if (COMPILE_CHECK) {
        PageBlockCollage(
          this.blocks,
          this.caption
        )
      }
      this.blocks.equalsTo(b.blocks) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockCover.CONSTRUCTOR -> {
      require(this is PageBlockCover && b is PageBlockCover)
      if (COMPILE_CHECK) {
        PageBlockCover(
          this.cover
        )
      }
      this.cover.equalsTo(b.cover)
    }
    PageBlockDetails.CONSTRUCTOR -> {
      require(this is PageBlockDetails && b is PageBlockDetails)
      if (COMPILE_CHECK) {
        PageBlockDetails(
          this.header,
          this.blocks,
          this.isOpen
        )
      }
      this.isOpen == b.isOpen &&
      this.header.equalsTo(b.header) &&
      this.blocks.equalsTo(b.blocks)
    }
    PageBlockDocument.CONSTRUCTOR -> {
      require(this is PageBlockDocument && b is PageBlockDocument)
      if (COMPILE_CHECK) {
        PageBlockDocument(
          this.document,
          this.caption
        )
      }
      this.document.equalsTo(b.document) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockEmbedded.CONSTRUCTOR -> {
      require(this is PageBlockEmbedded && b is PageBlockEmbedded)
      if (COMPILE_CHECK) {
        PageBlockEmbedded(
          this.url,
          this.html,
          this.posterPhoto,
          this.width,
          this.height,
          this.caption,
          this.isFullWidth,
          this.allowScrolling
        )
      }
      this.width == b.width &&
      this.height == b.height &&
      this.isFullWidth == b.isFullWidth &&
      this.allowScrolling == b.allowScrolling &&
      this.url.equalsOrEmpty(b.url) &&
      this.html.equalsOrEmpty(b.html) &&
      this.posterPhoto.equalsTo(b.posterPhoto) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockEmbeddedPost.CONSTRUCTOR -> {
      require(this is PageBlockEmbeddedPost && b is PageBlockEmbeddedPost)
      if (COMPILE_CHECK) {
        PageBlockEmbeddedPost(
          this.url,
          this.author,
          this.authorPhoto,
          this.date,
          this.blocks,
          this.caption
        )
      }
      this.date == b.date &&
      this.url.equalsOrEmpty(b.url) &&
      this.author.equalsOrEmpty(b.author) &&
      this.authorPhoto.equalsTo(b.authorPhoto) &&
      this.blocks.equalsTo(b.blocks) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockExpandableBlockQuote.CONSTRUCTOR -> {
      require(this is PageBlockExpandableBlockQuote && b is PageBlockExpandableBlockQuote)
      if (COMPILE_CHECK) {
        PageBlockExpandableBlockQuote(
          this.blocks,
          this.credit
        )
      }
      this.blocks.equalsTo(b.blocks) &&
      this.credit.equalsTo(b.credit)
    }
    PageBlockFooter.CONSTRUCTOR -> {
      require(this is PageBlockFooter && b is PageBlockFooter)
      if (COMPILE_CHECK) {
        PageBlockFooter(
          this.footer
        )
      }
      this.footer.equalsTo(b.footer)
    }
    PageBlockHeader.CONSTRUCTOR -> {
      require(this is PageBlockHeader && b is PageBlockHeader)
      if (COMPILE_CHECK) {
        PageBlockHeader(
          this.header
        )
      }
      this.header.equalsTo(b.header)
    }
    PageBlockKicker.CONSTRUCTOR -> {
      require(this is PageBlockKicker && b is PageBlockKicker)
      if (COMPILE_CHECK) {
        PageBlockKicker(
          this.kicker
        )
      }
      this.kicker.equalsTo(b.kicker)
    }
    PageBlockList.CONSTRUCTOR -> {
      require(this is PageBlockList && b is PageBlockList)
      if (COMPILE_CHECK) {
        PageBlockList(
          this.items
        )
      }
      this.items.equalsTo(b.items)
    }
    PageBlockMap.CONSTRUCTOR -> {
      require(this is PageBlockMap && b is PageBlockMap)
      if (COMPILE_CHECK) {
        PageBlockMap(
          this.location,
          this.zoom,
          this.width,
          this.height,
          this.caption
        )
      }
      this.zoom == b.zoom &&
      this.width == b.width &&
      this.height == b.height &&
      this.location.equalsTo(b.location) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockMathematicalExpression.CONSTRUCTOR -> {
      require(this is PageBlockMathematicalExpression && b is PageBlockMathematicalExpression)
      if (COMPILE_CHECK) {
        PageBlockMathematicalExpression(
          this.expression
        )
      }
      this.expression.equalsOrEmpty(b.expression)
    }
    PageBlockParagraph.CONSTRUCTOR -> {
      require(this is PageBlockParagraph && b is PageBlockParagraph)
      if (COMPILE_CHECK) {
        PageBlockParagraph(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    PageBlockPhoto.CONSTRUCTOR -> {
      require(this is PageBlockPhoto && b is PageBlockPhoto)
      if (COMPILE_CHECK) {
        PageBlockPhoto(
          this.photo,
          this.caption,
          this.url,
          this.hasSpoiler
        )
      }
      this.hasSpoiler == b.hasSpoiler &&
      this.photo.equalsTo(b.photo) &&
      this.caption.equalsTo(b.caption) &&
      this.url.equalsOrEmpty(b.url)
    }
    PageBlockPreformatted.CONSTRUCTOR -> {
      require(this is PageBlockPreformatted && b is PageBlockPreformatted)
      if (COMPILE_CHECK) {
        PageBlockPreformatted(
          this.text,
          this.language
        )
      }
      this.text.equalsTo(b.text) &&
      this.language.equalsOrEmpty(b.language)
    }
    PageBlockPullQuote.CONSTRUCTOR -> {
      require(this is PageBlockPullQuote && b is PageBlockPullQuote)
      if (COMPILE_CHECK) {
        PageBlockPullQuote(
          this.text,
          this.credit
        )
      }
      this.text.equalsTo(b.text) &&
      this.credit.equalsTo(b.credit)
    }
    PageBlockRelatedArticles.CONSTRUCTOR -> {
      require(this is PageBlockRelatedArticles && b is PageBlockRelatedArticles)
      if (COMPILE_CHECK) {
        PageBlockRelatedArticles(
          this.header,
          this.articles
        )
      }
      this.header.equalsTo(b.header) &&
      this.articles.equalsTo(b.articles)
    }
    PageBlockSectionHeading.CONSTRUCTOR -> {
      require(this is PageBlockSectionHeading && b is PageBlockSectionHeading)
      if (COMPILE_CHECK) {
        PageBlockSectionHeading(
          this.text,
          this.size
        )
      }
      this.size == b.size &&
      this.text.equalsTo(b.text)
    }
    PageBlockSlideshow.CONSTRUCTOR -> {
      require(this is PageBlockSlideshow && b is PageBlockSlideshow)
      if (COMPILE_CHECK) {
        PageBlockSlideshow(
          this.blocks,
          this.caption
        )
      }
      this.blocks.equalsTo(b.blocks) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockSubheader.CONSTRUCTOR -> {
      require(this is PageBlockSubheader && b is PageBlockSubheader)
      if (COMPILE_CHECK) {
        PageBlockSubheader(
          this.subheader
        )
      }
      this.subheader.equalsTo(b.subheader)
    }
    PageBlockSubtitle.CONSTRUCTOR -> {
      require(this is PageBlockSubtitle && b is PageBlockSubtitle)
      if (COMPILE_CHECK) {
        PageBlockSubtitle(
          this.subtitle
        )
      }
      this.subtitle.equalsTo(b.subtitle)
    }
    PageBlockTable.CONSTRUCTOR -> {
      require(this is PageBlockTable && b is PageBlockTable)
      if (COMPILE_CHECK) {
        PageBlockTable(
          this.caption,
          this.cells,
          this.isBordered,
          this.isStriped,
          this.isCompact
        )
      }
      this.isBordered == b.isBordered &&
      this.isStriped == b.isStriped &&
      this.isCompact == b.isCompact &&
      this.caption.equalsTo(b.caption) &&
      this.cells.equalsTo(b.cells)
    }
    PageBlockThinking.CONSTRUCTOR -> {
      require(this is PageBlockThinking && b is PageBlockThinking)
      if (COMPILE_CHECK) {
        PageBlockThinking(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    PageBlockTitle.CONSTRUCTOR -> {
      require(this is PageBlockTitle && b is PageBlockTitle)
      if (COMPILE_CHECK) {
        PageBlockTitle(
          this.title
        )
      }
      this.title.equalsTo(b.title)
    }
    PageBlockVideo.CONSTRUCTOR -> {
      require(this is PageBlockVideo && b is PageBlockVideo)
      if (COMPILE_CHECK) {
        PageBlockVideo(
          this.video,
          this.caption,
          this.needAutoplay,
          this.isLooped,
          this.hasSpoiler
        )
      }
      this.needAutoplay == b.needAutoplay &&
      this.isLooped == b.isLooped &&
      this.hasSpoiler == b.hasSpoiler &&
      this.video.equalsTo(b.video) &&
      this.caption.equalsTo(b.caption)
    }
    PageBlockVoiceNote.CONSTRUCTOR -> {
      require(this is PageBlockVoiceNote && b is PageBlockVoiceNote)
      if (COMPILE_CHECK) {
        PageBlockVoiceNote(
          this.voiceNote,
          this.caption
        )
      }
      this.voiceNote.equalsTo(b.voiceNote) &&
      this.caption.equalsTo(b.caption)
    }
    else -> {
      assertPageBlock_4c80c997()
      throw unsupported(this)
    }
  }
}

fun Array<PageBlock>?.equalsTo(other: Array<PageBlock>?): Boolean = 
  this.contentEqualsOrEmpty(other, PageBlock::equalsTo)
fun PageBlockHorizontalAlignment?.equalsTo(other: PageBlockHorizontalAlignment?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    PageBlockHorizontalAlignmentCenter.CONSTRUCTOR,
    PageBlockHorizontalAlignmentLeft.CONSTRUCTOR,
    PageBlockHorizontalAlignmentRight.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertPageBlockHorizontalAlignment_c0d442f9()
      throw unsupported(this)
    }
  }
}

fun PageBlockVerticalAlignment?.equalsTo(other: PageBlockVerticalAlignment?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    PageBlockVerticalAlignmentBottom.CONSTRUCTOR,
    PageBlockVerticalAlignmentMiddle.CONSTRUCTOR,
    PageBlockVerticalAlignmentTop.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertPageBlockVerticalAlignment_1d620a05()
      throw unsupported(this)
    }
  }
}

fun PollVoteRestrictionReason?.equalsTo(other: PollVoteRestrictionReason?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    PollVoteRestrictionReasonClosed.CONSTRUCTOR,
    PollVoteRestrictionReasonOther.CONSTRUCTOR,
    PollVoteRestrictionReasonScheduled.CONSTRUCTOR,
    PollVoteRestrictionReasonYetUnsent.CONSTRUCTOR ->
      true // nothing to compare
    PollVoteRestrictionReasonCountryRestricted.CONSTRUCTOR -> {
      require(this is PollVoteRestrictionReasonCountryRestricted && b is PollVoteRestrictionReasonCountryRestricted)
      if (COMPILE_CHECK) {
        PollVoteRestrictionReasonCountryRestricted(
          this.countryCode
        )
      }
      this.countryCode.equalsOrEmpty(b.countryCode)
    }
    PollVoteRestrictionReasonMembershipRequired.CONSTRUCTOR -> {
      require(this is PollVoteRestrictionReasonMembershipRequired && b is PollVoteRestrictionReasonMembershipRequired)
      if (COMPILE_CHECK) {
        PollVoteRestrictionReasonMembershipRequired(
          this.chatId
        )
      }
      this.chatId == b.chatId
    }
    else -> {
      assertPollVoteRestrictionReason_25ecb885()
      throw unsupported(this)
    }
  }
}

fun ProxyType?.equalsTo(other: ProxyType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ProxyTypeHttp.CONSTRUCTOR -> {
      require(this is ProxyTypeHttp && b is ProxyTypeHttp)
      if (COMPILE_CHECK) {
        ProxyTypeHttp(
          this.username,
          this.password,
          this.httpOnly
        )
      }
      this.httpOnly == b.httpOnly &&
      this.username.equalsOrEmpty(b.username) &&
      this.password.equalsOrEmpty(b.password)
    }
    ProxyTypeMtproto.CONSTRUCTOR -> {
      require(this is ProxyTypeMtproto && b is ProxyTypeMtproto)
      if (COMPILE_CHECK) {
        ProxyTypeMtproto(
          this.secret
        )
      }
      this.secret.equalsOrEmpty(b.secret)
    }
    ProxyTypeSocks5.CONSTRUCTOR -> {
      require(this is ProxyTypeSocks5 && b is ProxyTypeSocks5)
      if (COMPILE_CHECK) {
        ProxyTypeSocks5(
          this.username,
          this.password
        )
      }
      this.username.equalsOrEmpty(b.username) &&
      this.password.equalsOrEmpty(b.password)
    }
    ProxyTypeWeb.CONSTRUCTOR -> {
      require(this is ProxyTypeWeb && b is ProxyTypeWeb)
      if (COMPILE_CHECK) {
        ProxyTypeWeb(
          this.path,
          this.secret
        )
      }
      this.path.equalsOrEmpty(b.path) &&
      this.secret.equalsOrEmpty(b.secret)
    }
    else -> {
      assertProxyType_40673e07()
      throw unsupported(this)
    }
  }
}

fun ReactionType?.equalsTo(other: ReactionType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ReactionTypePaid.CONSTRUCTOR ->
      true // nothing to compare
    ReactionTypeCustomEmoji.CONSTRUCTOR -> {
      require(this is ReactionTypeCustomEmoji && b is ReactionTypeCustomEmoji)
      if (COMPILE_CHECK) {
        ReactionTypeCustomEmoji(
          this.customEmojiId
        )
      }
      this.customEmojiId == b.customEmojiId
    }
    ReactionTypeEmoji.CONSTRUCTOR -> {
      require(this is ReactionTypeEmoji && b is ReactionTypeEmoji)
      if (COMPILE_CHECK) {
        ReactionTypeEmoji(
          this.emoji
        )
      }
      this.emoji.equalsOrEmpty(b.emoji)
    }
    else -> {
      assertReactionType_43844388()
      throw unsupported(this)
    }
  }
}

fun ReplyMarkup?.equalsTo(other: ReplyMarkup?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    ReplyMarkupForceReply.CONSTRUCTOR -> {
      require(this is ReplyMarkupForceReply && b is ReplyMarkupForceReply)
      if (COMPILE_CHECK) {
        ReplyMarkupForceReply(
          this.isPersonal,
          this.inputFieldPlaceholder
        )
      }
      this.isPersonal == b.isPersonal &&
      this.inputFieldPlaceholder.equalsOrEmpty(b.inputFieldPlaceholder)
    }
    ReplyMarkupInlineKeyboard.CONSTRUCTOR -> {
      require(this is ReplyMarkupInlineKeyboard && b is ReplyMarkupInlineKeyboard)
      if (COMPILE_CHECK) {
        ReplyMarkupInlineKeyboard(
          this.rows,
          this.forceReply
        )
      }
      this.forceReply == b.forceReply &&
      this.rows.equalsTo(b.rows)
    }
    ReplyMarkupRemoveKeyboard.CONSTRUCTOR -> {
      require(this is ReplyMarkupRemoveKeyboard && b is ReplyMarkupRemoveKeyboard)
      if (COMPILE_CHECK) {
        ReplyMarkupRemoveKeyboard(
          this.isPersonal
        )
      }
      this.isPersonal == b.isPersonal
    }
    ReplyMarkupShowKeyboard.CONSTRUCTOR -> {
      require(this is ReplyMarkupShowKeyboard && b is ReplyMarkupShowKeyboard)
      if (COMPILE_CHECK) {
        ReplyMarkupShowKeyboard(
          this.rows,
          this.isPersistent,
          this.resizeKeyboard,
          this.oneTime,
          this.isPersonal,
          this.forceReply,
          this.inputFieldPlaceholder
        )
      }
      this.isPersistent == b.isPersistent &&
      this.resizeKeyboard == b.resizeKeyboard &&
      this.oneTime == b.oneTime &&
      this.isPersonal == b.isPersonal &&
      this.forceReply == b.forceReply &&
      this.rows.equalsTo(b.rows) &&
      this.inputFieldPlaceholder.equalsOrEmpty(b.inputFieldPlaceholder)
    }
    else -> {
      assertReplyMarkup_d6ebcdbe()
      throw unsupported(this)
    }
  }
}

fun RichMessageSource?.equalsTo(other: RichMessageSource?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    RichMessageSourceBlocks.CONSTRUCTOR -> {
      require(this is RichMessageSourceBlocks && b is RichMessageSourceBlocks)
      if (COMPILE_CHECK) {
        RichMessageSourceBlocks(
          this.blocks
        )
      }
      this.blocks.equalsTo(b.blocks)
    }
    RichMessageSourceHtml.CONSTRUCTOR -> {
      require(this is RichMessageSourceHtml && b is RichMessageSourceHtml)
      if (COMPILE_CHECK) {
        RichMessageSourceHtml(
          this.text,
          this.media
        )
      }
      this.text.equalsOrEmpty(b.text) &&
      this.media.equalsTo(b.media)
    }
    RichMessageSourceMarkdown.CONSTRUCTOR -> {
      require(this is RichMessageSourceMarkdown && b is RichMessageSourceMarkdown)
      if (COMPILE_CHECK) {
        RichMessageSourceMarkdown(
          this.text,
          this.media
        )
      }
      this.text.equalsOrEmpty(b.text) &&
      this.media.equalsTo(b.media)
    }
    else -> {
      assertRichMessageSource_4a0690ed()
      throw unsupported(this)
    }
  }
}

fun RichText?.equalsTo(other: RichText?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    RichTextAnchor.CONSTRUCTOR -> {
      require(this is RichTextAnchor && b is RichTextAnchor)
      if (COMPILE_CHECK) {
        RichTextAnchor(
          this.name
        )
      }
      this.name.equalsOrEmpty(b.name)
    }
    RichTextAnchorLink.CONSTRUCTOR -> {
      require(this is RichTextAnchorLink && b is RichTextAnchorLink)
      if (COMPILE_CHECK) {
        RichTextAnchorLink(
          this.text,
          this.anchorName,
          this.url
        )
      }
      this.text.equalsTo(b.text) &&
      this.anchorName.equalsOrEmpty(b.anchorName) &&
      this.url.equalsOrEmpty(b.url)
    }
    RichTextBankCardNumber.CONSTRUCTOR -> {
      require(this is RichTextBankCardNumber && b is RichTextBankCardNumber)
      if (COMPILE_CHECK) {
        RichTextBankCardNumber(
          this.text,
          this.bankCardNumber
        )
      }
      this.text.equalsTo(b.text) &&
      this.bankCardNumber.equalsOrEmpty(b.bankCardNumber)
    }
    RichTextBold.CONSTRUCTOR -> {
      require(this is RichTextBold && b is RichTextBold)
      if (COMPILE_CHECK) {
        RichTextBold(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextBotCommand.CONSTRUCTOR -> {
      require(this is RichTextBotCommand && b is RichTextBotCommand)
      if (COMPILE_CHECK) {
        RichTextBotCommand(
          this.text,
          this.botCommand
        )
      }
      this.text.equalsTo(b.text) &&
      this.botCommand.equalsOrEmpty(b.botCommand)
    }
    RichTextButton.CONSTRUCTOR -> {
      require(this is RichTextButton && b is RichTextButton)
      if (COMPILE_CHECK) {
        RichTextButton(
          this.button
        )
      }
      this.button.equalsTo(b.button)
    }
    RichTextCashtag.CONSTRUCTOR -> {
      require(this is RichTextCashtag && b is RichTextCashtag)
      if (COMPILE_CHECK) {
        RichTextCashtag(
          this.text,
          this.cashtag
        )
      }
      this.text.equalsTo(b.text) &&
      this.cashtag.equalsOrEmpty(b.cashtag)
    }
    RichTextCustomEmoji.CONSTRUCTOR -> {
      require(this is RichTextCustomEmoji && b is RichTextCustomEmoji)
      if (COMPILE_CHECK) {
        RichTextCustomEmoji(
          this.customEmojiId,
          this.alternativeText
        )
      }
      this.customEmojiId == b.customEmojiId &&
      this.alternativeText.equalsOrEmpty(b.alternativeText)
    }
    RichTextDateTime.CONSTRUCTOR -> {
      require(this is RichTextDateTime && b is RichTextDateTime)
      if (COMPILE_CHECK) {
        RichTextDateTime(
          this.text,
          this.unixTime,
          this.formattingType
        )
      }
      this.unixTime == b.unixTime &&
      this.text.equalsTo(b.text) &&
      this.formattingType.equalsTo(b.formattingType)
    }
    RichTextDiff.CONSTRUCTOR -> {
      require(this is RichTextDiff && b is RichTextDiff)
      if (COMPILE_CHECK) {
        RichTextDiff(
          this.text,
          this.oldText
        )
      }
      this.text.equalsTo(b.text) &&
      this.oldText.equalsTo(b.oldText)
    }
    RichTextEmailAddress.CONSTRUCTOR -> {
      require(this is RichTextEmailAddress && b is RichTextEmailAddress)
      if (COMPILE_CHECK) {
        RichTextEmailAddress(
          this.text,
          this.emailAddress
        )
      }
      this.text.equalsTo(b.text) &&
      this.emailAddress.equalsOrEmpty(b.emailAddress)
    }
    RichTextFixed.CONSTRUCTOR -> {
      require(this is RichTextFixed && b is RichTextFixed)
      if (COMPILE_CHECK) {
        RichTextFixed(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextHashtag.CONSTRUCTOR -> {
      require(this is RichTextHashtag && b is RichTextHashtag)
      if (COMPILE_CHECK) {
        RichTextHashtag(
          this.text,
          this.hashtag
        )
      }
      this.text.equalsTo(b.text) &&
      this.hashtag.equalsOrEmpty(b.hashtag)
    }
    RichTextIcon.CONSTRUCTOR -> {
      require(this is RichTextIcon && b is RichTextIcon)
      if (COMPILE_CHECK) {
        RichTextIcon(
          this.document,
          this.width,
          this.height
        )
      }
      this.width == b.width &&
      this.height == b.height &&
      this.document.equalsTo(b.document)
    }
    RichTextItalic.CONSTRUCTOR -> {
      require(this is RichTextItalic && b is RichTextItalic)
      if (COMPILE_CHECK) {
        RichTextItalic(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextMarked.CONSTRUCTOR -> {
      require(this is RichTextMarked && b is RichTextMarked)
      if (COMPILE_CHECK) {
        RichTextMarked(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextMathematicalExpression.CONSTRUCTOR -> {
      require(this is RichTextMathematicalExpression && b is RichTextMathematicalExpression)
      if (COMPILE_CHECK) {
        RichTextMathematicalExpression(
          this.expression
        )
      }
      this.expression.equalsOrEmpty(b.expression)
    }
    RichTextMention.CONSTRUCTOR -> {
      require(this is RichTextMention && b is RichTextMention)
      if (COMPILE_CHECK) {
        RichTextMention(
          this.text,
          this.username
        )
      }
      this.text.equalsTo(b.text) &&
      this.username.equalsOrEmpty(b.username)
    }
    RichTextMentionName.CONSTRUCTOR -> {
      require(this is RichTextMentionName && b is RichTextMentionName)
      if (COMPILE_CHECK) {
        RichTextMentionName(
          this.text,
          this.userId
        )
      }
      this.userId == b.userId &&
      this.text.equalsTo(b.text)
    }
    RichTextPhoneNumber.CONSTRUCTOR -> {
      require(this is RichTextPhoneNumber && b is RichTextPhoneNumber)
      if (COMPILE_CHECK) {
        RichTextPhoneNumber(
          this.text,
          this.phoneNumber
        )
      }
      this.text.equalsTo(b.text) &&
      this.phoneNumber.equalsOrEmpty(b.phoneNumber)
    }
    RichTextPlain.CONSTRUCTOR -> {
      require(this is RichTextPlain && b is RichTextPlain)
      if (COMPILE_CHECK) {
        RichTextPlain(
          this.text
        )
      }
      this.text.equalsOrEmpty(b.text)
    }
    RichTextReference.CONSTRUCTOR -> {
      require(this is RichTextReference && b is RichTextReference)
      if (COMPILE_CHECK) {
        RichTextReference(
          this.name,
          this.text
        )
      }
      this.name.equalsOrEmpty(b.name) &&
      this.text.equalsTo(b.text)
    }
    RichTextReferenceLink.CONSTRUCTOR -> {
      require(this is RichTextReferenceLink && b is RichTextReferenceLink)
      if (COMPILE_CHECK) {
        RichTextReferenceLink(
          this.text,
          this.referenceName,
          this.url
        )
      }
      this.text.equalsTo(b.text) &&
      this.referenceName.equalsOrEmpty(b.referenceName) &&
      this.url.equalsOrEmpty(b.url)
    }
    RichTextSpoiler.CONSTRUCTOR -> {
      require(this is RichTextSpoiler && b is RichTextSpoiler)
      if (COMPILE_CHECK) {
        RichTextSpoiler(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextStrikethrough.CONSTRUCTOR -> {
      require(this is RichTextStrikethrough && b is RichTextStrikethrough)
      if (COMPILE_CHECK) {
        RichTextStrikethrough(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextSubscript.CONSTRUCTOR -> {
      require(this is RichTextSubscript && b is RichTextSubscript)
      if (COMPILE_CHECK) {
        RichTextSubscript(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextSuperscript.CONSTRUCTOR -> {
      require(this is RichTextSuperscript && b is RichTextSuperscript)
      if (COMPILE_CHECK) {
        RichTextSuperscript(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextTonAddress.CONSTRUCTOR -> {
      require(this is RichTextTonAddress && b is RichTextTonAddress)
      if (COMPILE_CHECK) {
        RichTextTonAddress(
          this.text,
          this.address
        )
      }
      this.text.equalsTo(b.text) &&
      this.address.equalsOrEmpty(b.address)
    }
    RichTextUnderline.CONSTRUCTOR -> {
      require(this is RichTextUnderline && b is RichTextUnderline)
      if (COMPILE_CHECK) {
        RichTextUnderline(
          this.text
        )
      }
      this.text.equalsTo(b.text)
    }
    RichTextUrl.CONSTRUCTOR -> {
      require(this is RichTextUrl && b is RichTextUrl)
      if (COMPILE_CHECK) {
        RichTextUrl(
          this.text,
          this.url,
          this.isCached
        )
      }
      this.isCached == b.isCached &&
      this.text.equalsTo(b.text) &&
      this.url.equalsOrEmpty(b.url)
    }
    RichTexts.CONSTRUCTOR -> {
      require(this is RichTexts && b is RichTexts)
      if (COMPILE_CHECK) {
        RichTexts(
          this.texts
        )
      }
      this.texts.equalsTo(b.texts)
    }
    else -> {
      assertRichText_801eae96()
      throw unsupported(this)
    }
  }
}

fun Array<RichText>?.equalsTo(other: Array<RichText>?): Boolean = 
  this.contentEqualsOrEmpty(other, RichText::equalsTo)
fun SettingsSection?.equalsTo(other: SettingsSection?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    SettingsSectionAskQuestion.CONSTRUCTOR,
    SettingsSectionFaq.CONSTRUCTOR,
    SettingsSectionFeatures.CONSTRUCTOR,
    SettingsSectionMyGrams.CONSTRUCTOR,
    SettingsSectionPremium.CONSTRUCTOR,
    SettingsSectionPrivacyPolicy.CONSTRUCTOR,
    SettingsSectionSearch.CONSTRUCTOR ->
      true // nothing to compare
    SettingsSectionAppearance.CONSTRUCTOR -> {
      require(this is SettingsSectionAppearance && b is SettingsSectionAppearance)
      if (COMPILE_CHECK) {
        SettingsSectionAppearance(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionBusiness.CONSTRUCTOR -> {
      require(this is SettingsSectionBusiness && b is SettingsSectionBusiness)
      if (COMPILE_CHECK) {
        SettingsSectionBusiness(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionChatFolders.CONSTRUCTOR -> {
      require(this is SettingsSectionChatFolders && b is SettingsSectionChatFolders)
      if (COMPILE_CHECK) {
        SettingsSectionChatFolders(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionDataAndStorage.CONSTRUCTOR -> {
      require(this is SettingsSectionDataAndStorage && b is SettingsSectionDataAndStorage)
      if (COMPILE_CHECK) {
        SettingsSectionDataAndStorage(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionDevices.CONSTRUCTOR -> {
      require(this is SettingsSectionDevices && b is SettingsSectionDevices)
      if (COMPILE_CHECK) {
        SettingsSectionDevices(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionEditProfile.CONSTRUCTOR -> {
      require(this is SettingsSectionEditProfile && b is SettingsSectionEditProfile)
      if (COMPILE_CHECK) {
        SettingsSectionEditProfile(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionInAppBrowser.CONSTRUCTOR -> {
      require(this is SettingsSectionInAppBrowser && b is SettingsSectionInAppBrowser)
      if (COMPILE_CHECK) {
        SettingsSectionInAppBrowser(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionLanguage.CONSTRUCTOR -> {
      require(this is SettingsSectionLanguage && b is SettingsSectionLanguage)
      if (COMPILE_CHECK) {
        SettingsSectionLanguage(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionMyStars.CONSTRUCTOR -> {
      require(this is SettingsSectionMyStars && b is SettingsSectionMyStars)
      if (COMPILE_CHECK) {
        SettingsSectionMyStars(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionNotifications.CONSTRUCTOR -> {
      require(this is SettingsSectionNotifications && b is SettingsSectionNotifications)
      if (COMPILE_CHECK) {
        SettingsSectionNotifications(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionPowerSaving.CONSTRUCTOR -> {
      require(this is SettingsSectionPowerSaving && b is SettingsSectionPowerSaving)
      if (COMPILE_CHECK) {
        SettingsSectionPowerSaving(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionPrivacyAndSecurity.CONSTRUCTOR -> {
      require(this is SettingsSectionPrivacyAndSecurity && b is SettingsSectionPrivacyAndSecurity)
      if (COMPILE_CHECK) {
        SettingsSectionPrivacyAndSecurity(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionQrCode.CONSTRUCTOR -> {
      require(this is SettingsSectionQrCode && b is SettingsSectionQrCode)
      if (COMPILE_CHECK) {
        SettingsSectionQrCode(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    SettingsSectionSendGift.CONSTRUCTOR -> {
      require(this is SettingsSectionSendGift && b is SettingsSectionSendGift)
      if (COMPILE_CHECK) {
        SettingsSectionSendGift(
          this.subsection
        )
      }
      this.subsection.equalsOrEmpty(b.subsection)
    }
    else -> {
      assertSettingsSection_c6f544dd()
      throw unsupported(this)
    }
  }
}

fun SpeechRecognitionResult?.equalsTo(other: SpeechRecognitionResult?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    SpeechRecognitionResultError.CONSTRUCTOR -> {
      require(this is SpeechRecognitionResultError && b is SpeechRecognitionResultError)
      if (COMPILE_CHECK) {
        SpeechRecognitionResultError(
          this.error
        )
      }
      this.error.equalsTo(b.error)
    }
    SpeechRecognitionResultPending.CONSTRUCTOR -> {
      require(this is SpeechRecognitionResultPending && b is SpeechRecognitionResultPending)
      if (COMPILE_CHECK) {
        SpeechRecognitionResultPending(
          this.partialText
        )
      }
      this.partialText.equalsOrEmpty(b.partialText)
    }
    SpeechRecognitionResultText.CONSTRUCTOR -> {
      require(this is SpeechRecognitionResultText && b is SpeechRecognitionResultText)
      if (COMPILE_CHECK) {
        SpeechRecognitionResultText(
          this.text
        )
      }
      this.text.equalsOrEmpty(b.text)
    }
    else -> {
      assertSpeechRecognitionResult_537e9541()
      throw unsupported(this)
    }
  }
}

fun StickerFormat?.equalsTo(other: StickerFormat?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    StickerFormatTgs.CONSTRUCTOR,
    StickerFormatWebm.CONSTRUCTOR,
    StickerFormatWebp.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertStickerFormat_4fea4648()
      throw unsupported(this)
    }
  }
}

fun StickerFullType?.equalsTo(other: StickerFullType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    StickerFullTypeCustomEmoji.CONSTRUCTOR -> {
      require(this is StickerFullTypeCustomEmoji && b is StickerFullTypeCustomEmoji)
      if (COMPILE_CHECK) {
        StickerFullTypeCustomEmoji(
          this.customEmojiId,
          this.needsRepainting
        )
      }
      this.customEmojiId == b.customEmojiId &&
      this.needsRepainting == b.needsRepainting
    }
    StickerFullTypeMask.CONSTRUCTOR -> {
      require(this is StickerFullTypeMask && b is StickerFullTypeMask)
      if (COMPILE_CHECK) {
        StickerFullTypeMask(
          this.maskPosition
        )
      }
      this.maskPosition.equalsTo(b.maskPosition)
    }
    StickerFullTypeRegular.CONSTRUCTOR -> {
      require(this is StickerFullTypeRegular && b is StickerFullTypeRegular)
      if (COMPILE_CHECK) {
        StickerFullTypeRegular(
          this.premiumAnimation
        )
      }
      this.premiumAnimation.equalsTo(b.premiumAnimation)
    }
    else -> {
      assertStickerFullType_466eed9d()
      throw unsupported(this)
    }
  }
}

fun StickerType?.equalsTo(other: StickerType?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    StickerTypeCustomEmoji.CONSTRUCTOR,
    StickerTypeMask.CONSTRUCTOR,
    StickerTypeRegular.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertStickerType_cc811bb7()
      throw unsupported(this)
    }
  }
}

fun StoryContentType?.equalsTo(other: StoryContentType?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    StoryContentTypeLive.CONSTRUCTOR,
    StoryContentTypePhoto.CONSTRUCTOR,
    StoryContentTypeUnsupported.CONSTRUCTOR,
    StoryContentTypeVideo.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertStoryContentType_ab4df18c()
      throw unsupported(this)
    }
  }
}

fun StoryList?.equalsTo(other: StoryList?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    StoryListArchive.CONSTRUCTOR,
    StoryListMain.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertStoryList_cf1e963()
      throw unsupported(this)
    }
  }
}

@OptIn(ExperimentalContracts::class)
fun SuggestedAction?.equalsTo(other: SuggestedAction?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    SuggestedActionAddLoginPasskey.CONSTRUCTOR,
    SuggestedActionCheckPassword.CONSTRUCTOR,
    SuggestedActionCheckPhoneNumber.CONSTRUCTOR,
    SuggestedActionEnableArchiveAndMuteNewChats.CONSTRUCTOR,
    SuggestedActionExtendStarSubscriptions.CONSTRUCTOR,
    SuggestedActionGiftPremiumForChristmas.CONSTRUCTOR,
    SuggestedActionRestorePremium.CONSTRUCTOR,
    SuggestedActionSetBirthdate.CONSTRUCTOR,
    SuggestedActionSetProfilePhoto.CONSTRUCTOR,
    SuggestedActionSubscribeToAnnualPremium.CONSTRUCTOR,
    SuggestedActionUpgradePremium.CONSTRUCTOR,
    SuggestedActionViewChecksHint.CONSTRUCTOR,
    SuggestedActionViewFirstTonWalletTransferHint.CONSTRUCTOR ->
      true // nothing to compare
    SuggestedActionConvertToBroadcastGroup.CONSTRUCTOR -> {
      require(this is SuggestedActionConvertToBroadcastGroup && b is SuggestedActionConvertToBroadcastGroup)
      if (COMPILE_CHECK) {
        SuggestedActionConvertToBroadcastGroup(
          this.supergroupId
        )
      }
      this.supergroupId == b.supergroupId
    }
    SuggestedActionCustom.CONSTRUCTOR -> {
      require(this is SuggestedActionCustom && b is SuggestedActionCustom)
      if (COMPILE_CHECK) {
        SuggestedActionCustom(
          this.name,
          this.title,
          this.description,
          this.url
        )
      }
      this.name.equalsOrEmpty(b.name) &&
      this.title.equalsTo(b.title) &&
      this.description.equalsTo(b.description) &&
      this.url.equalsOrEmpty(b.url)
    }
    SuggestedActionExtendPremium.CONSTRUCTOR -> {
      require(this is SuggestedActionExtendPremium && b is SuggestedActionExtendPremium)
      if (COMPILE_CHECK) {
        SuggestedActionExtendPremium(
          this.managePremiumSubscriptionUrl
        )
      }
      this.managePremiumSubscriptionUrl.equalsOrEmpty(b.managePremiumSubscriptionUrl)
    }
    SuggestedActionSetLoginEmailAddress.CONSTRUCTOR -> {
      require(this is SuggestedActionSetLoginEmailAddress && b is SuggestedActionSetLoginEmailAddress)
      if (COMPILE_CHECK) {
        SuggestedActionSetLoginEmailAddress(
          this.canBeHidden
        )
      }
      this.canBeHidden == b.canBeHidden
    }
    SuggestedActionSetPassword.CONSTRUCTOR -> {
      require(this is SuggestedActionSetPassword && b is SuggestedActionSetPassword)
      if (COMPILE_CHECK) {
        SuggestedActionSetPassword(
          this.authorizationDelay
        )
      }
      this.authorizationDelay == b.authorizationDelay
    }
    else -> {
      assertSuggestedAction_17e8d183()
      throw unsupported(this)
    }
  }
}

fun TargetChat?.equalsTo(other: TargetChat?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    TargetChatCurrent.CONSTRUCTOR ->
      true // nothing to compare
    TargetChatChosen.CONSTRUCTOR -> {
      require(this is TargetChatChosen && b is TargetChatChosen)
      if (COMPILE_CHECK) {
        TargetChatChosen(
          this.types
        )
      }
      this.types.equalsTo(b.types)
    }
    TargetChatInternalLink.CONSTRUCTOR -> {
      require(this is TargetChatInternalLink && b is TargetChatInternalLink)
      if (COMPILE_CHECK) {
        TargetChatInternalLink(
          this.link
        )
      }
      this.link.equalsTo(b.link)
    }
    else -> {
      assertTargetChat_75ff347c()
      throw unsupported(this)
    }
  }
}

fun TextEntityType?.equalsTo(other: TextEntityType?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    TextEntityTypeBankCardNumber.CONSTRUCTOR,
    TextEntityTypeBlockQuote.CONSTRUCTOR,
    TextEntityTypeBold.CONSTRUCTOR,
    TextEntityTypeBotCommand.CONSTRUCTOR,
    TextEntityTypeCashtag.CONSTRUCTOR,
    TextEntityTypeCode.CONSTRUCTOR,
    TextEntityTypeEmailAddress.CONSTRUCTOR,
    TextEntityTypeExpandableBlockQuote.CONSTRUCTOR,
    TextEntityTypeHashtag.CONSTRUCTOR,
    TextEntityTypeItalic.CONSTRUCTOR,
    TextEntityTypeMention.CONSTRUCTOR,
    TextEntityTypePhoneNumber.CONSTRUCTOR,
    TextEntityTypePre.CONSTRUCTOR,
    TextEntityTypeSpoiler.CONSTRUCTOR,
    TextEntityTypeStrikethrough.CONSTRUCTOR,
    TextEntityTypeTonAddress.CONSTRUCTOR,
    TextEntityTypeUnderline.CONSTRUCTOR,
    TextEntityTypeUrl.CONSTRUCTOR ->
      true // nothing to compare
    TextEntityTypeCustomEmoji.CONSTRUCTOR -> {
      require(this is TextEntityTypeCustomEmoji && b is TextEntityTypeCustomEmoji)
      if (COMPILE_CHECK) {
        TextEntityTypeCustomEmoji(
          this.customEmojiId
        )
      }
      this.customEmojiId == b.customEmojiId
    }
    TextEntityTypeDateTime.CONSTRUCTOR -> {
      require(this is TextEntityTypeDateTime && b is TextEntityTypeDateTime)
      if (COMPILE_CHECK) {
        TextEntityTypeDateTime(
          this.unixTime,
          this.formattingType
        )
      }
      this.unixTime == b.unixTime &&
      this.formattingType.equalsTo(b.formattingType)
    }
    TextEntityTypeMediaTimestamp.CONSTRUCTOR -> {
      require(this is TextEntityTypeMediaTimestamp && b is TextEntityTypeMediaTimestamp)
      if (COMPILE_CHECK) {
        TextEntityTypeMediaTimestamp(
          this.mediaTimestamp
        )
      }
      this.mediaTimestamp == b.mediaTimestamp
    }
    TextEntityTypeMentionName.CONSTRUCTOR -> {
      require(this is TextEntityTypeMentionName && b is TextEntityTypeMentionName)
      if (COMPILE_CHECK) {
        TextEntityTypeMentionName(
          this.userId
        )
      }
      this.userId == b.userId
    }
    TextEntityTypePreCode.CONSTRUCTOR -> {
      require(this is TextEntityTypePreCode && b is TextEntityTypePreCode)
      if (COMPILE_CHECK) {
        TextEntityTypePreCode(
          this.language
        )
      }
      this.language.equalsOrEmpty(b.language)
    }
    TextEntityTypeTextUrl.CONSTRUCTOR -> {
      require(this is TextEntityTypeTextUrl && b is TextEntityTypeTextUrl)
      if (COMPILE_CHECK) {
        TextEntityTypeTextUrl(
          this.url
        )
      }
      this.url.equalsOrEmpty(b.url)
    }
    else -> {
      assertTextEntityType_b8214790()
      throw unsupported(this)
    }
  }
}

fun ThumbnailFormat?.equalsTo(other: ThumbnailFormat?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    ThumbnailFormatGif.CONSTRUCTOR,
    ThumbnailFormatJpeg.CONSTRUCTOR,
    ThumbnailFormatMpeg4.CONSTRUCTOR,
    ThumbnailFormatPng.CONSTRUCTOR,
    ThumbnailFormatTgs.CONSTRUCTOR,
    ThumbnailFormatWebm.CONSTRUCTOR,
    ThumbnailFormatWebp.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertThumbnailFormat_bf2b0de0()
      throw unsupported(this)
    }
  }
}

fun TonConnectConnectItem?.equalsTo(other: TonConnectConnectItem?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    TonConnectConnectItemAddress.CONSTRUCTOR -> {
      require(this is TonConnectConnectItemAddress && b is TonConnectConnectItemAddress)
      if (COMPILE_CHECK) {
        TonConnectConnectItemAddress(
          this.network
        )
      }
      this.network.equalsOrEmpty(b.network)
    }
    TonConnectConnectItemProof.CONSTRUCTOR -> {
      require(this is TonConnectConnectItemProof && b is TonConnectConnectItemProof)
      if (COMPILE_CHECK) {
        TonConnectConnectItemProof(
          this.payload
        )
      }
      this.payload.equalsOrEmpty(b.payload)
    }
    else -> {
      assertTonConnectConnectItem_d35ae2f2()
      throw unsupported(this)
    }
  }
}

fun Array<TonConnectConnectItem>?.equalsTo(other: Array<TonConnectConnectItem>?): Boolean = 
  this.contentEqualsOrEmpty(other, TonConnectConnectItem::equalsTo)
fun TonWalletTransferReceiver?.equalsTo(other: TonWalletTransferReceiver?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    TonWalletTransferReceiverAddress.CONSTRUCTOR -> {
      require(this is TonWalletTransferReceiverAddress && b is TonWalletTransferReceiverAddress)
      if (COMPILE_CHECK) {
        TonWalletTransferReceiverAddress(
          this.address
        )
      }
      this.address.equalsOrEmpty(b.address)
    }
    TonWalletTransferReceiverUser.CONSTRUCTOR -> {
      require(this is TonWalletTransferReceiverUser && b is TonWalletTransferReceiverUser)
      if (COMPILE_CHECK) {
        TonWalletTransferReceiverUser(
          this.username
        )
      }
      this.username.equalsOrEmpty(b.username)
    }
    else -> {
      assertTonWalletTransferReceiver_695d017b()
      throw unsupported(this)
    }
  }
}

fun UpgradedGiftAttributeRarity?.equalsTo(other: UpgradedGiftAttributeRarity?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    UpgradedGiftAttributeRarityEpic.CONSTRUCTOR,
    UpgradedGiftAttributeRarityLegendary.CONSTRUCTOR,
    UpgradedGiftAttributeRarityRare.CONSTRUCTOR,
    UpgradedGiftAttributeRarityUncommon.CONSTRUCTOR ->
      true // nothing to compare
    UpgradedGiftAttributeRarityPerMille.CONSTRUCTOR -> {
      require(this is UpgradedGiftAttributeRarityPerMille && b is UpgradedGiftAttributeRarityPerMille)
      if (COMPILE_CHECK) {
        UpgradedGiftAttributeRarityPerMille(
          this.perMille
        )
      }
      this.perMille == b.perMille
    }
    else -> {
      assertUpgradedGiftAttributeRarity_23ca7218()
      throw unsupported(this)
    }
  }
}

fun UserPrivacySettingRule?.equalsTo(other: UserPrivacySettingRule?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    UserPrivacySettingRuleAllowAll.CONSTRUCTOR,
    UserPrivacySettingRuleAllowBots.CONSTRUCTOR,
    UserPrivacySettingRuleAllowContacts.CONSTRUCTOR,
    UserPrivacySettingRuleAllowPremiumUsers.CONSTRUCTOR,
    UserPrivacySettingRuleRestrictAll.CONSTRUCTOR,
    UserPrivacySettingRuleRestrictBots.CONSTRUCTOR,
    UserPrivacySettingRuleRestrictContacts.CONSTRUCTOR ->
      true // nothing to compare
    UserPrivacySettingRuleAllowChatMembers.CONSTRUCTOR -> {
      require(this is UserPrivacySettingRuleAllowChatMembers && b is UserPrivacySettingRuleAllowChatMembers)
      if (COMPILE_CHECK) {
        UserPrivacySettingRuleAllowChatMembers(
          this.chatIds
        )
      }
      this.chatIds.contentEqualsOrEmpty(b.chatIds)
    }
    UserPrivacySettingRuleAllowUsers.CONSTRUCTOR -> {
      require(this is UserPrivacySettingRuleAllowUsers && b is UserPrivacySettingRuleAllowUsers)
      if (COMPILE_CHECK) {
        UserPrivacySettingRuleAllowUsers(
          this.userIds
        )
      }
      this.userIds.contentEqualsOrEmpty(b.userIds)
    }
    UserPrivacySettingRuleRestrictChatMembers.CONSTRUCTOR -> {
      require(this is UserPrivacySettingRuleRestrictChatMembers && b is UserPrivacySettingRuleRestrictChatMembers)
      if (COMPILE_CHECK) {
        UserPrivacySettingRuleRestrictChatMembers(
          this.chatIds
        )
      }
      this.chatIds.contentEqualsOrEmpty(b.chatIds)
    }
    UserPrivacySettingRuleRestrictUsers.CONSTRUCTOR -> {
      require(this is UserPrivacySettingRuleRestrictUsers && b is UserPrivacySettingRuleRestrictUsers)
      if (COMPILE_CHECK) {
        UserPrivacySettingRuleRestrictUsers(
          this.userIds
        )
      }
      this.userIds.contentEqualsOrEmpty(b.userIds)
    }
    else -> {
      assertUserPrivacySettingRule_58b21786()
      throw unsupported(this)
    }
  }
}

fun UserStatus?.equalsTo(other: UserStatus?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    UserStatusEmpty.CONSTRUCTOR ->
      true // nothing to compare
    UserStatusLastMonth.CONSTRUCTOR -> {
      require(this is UserStatusLastMonth && b is UserStatusLastMonth)
      if (COMPILE_CHECK) {
        UserStatusLastMonth(
          this.byMyPrivacySettings
        )
      }
      this.byMyPrivacySettings == b.byMyPrivacySettings
    }
    UserStatusLastWeek.CONSTRUCTOR -> {
      require(this is UserStatusLastWeek && b is UserStatusLastWeek)
      if (COMPILE_CHECK) {
        UserStatusLastWeek(
          this.byMyPrivacySettings
        )
      }
      this.byMyPrivacySettings == b.byMyPrivacySettings
    }
    UserStatusOffline.CONSTRUCTOR -> {
      require(this is UserStatusOffline && b is UserStatusOffline)
      if (COMPILE_CHECK) {
        UserStatusOffline(
          this.wasOnline
        )
      }
      this.wasOnline == b.wasOnline
    }
    UserStatusOnline.CONSTRUCTOR -> {
      require(this is UserStatusOnline && b is UserStatusOnline)
      if (COMPILE_CHECK) {
        UserStatusOnline(
          this.expires
        )
      }
      this.expires == b.expires
    }
    UserStatusRecently.CONSTRUCTOR -> {
      require(this is UserStatusRecently && b is UserStatusRecently)
      if (COMPILE_CHECK) {
        UserStatusRecently(
          this.byMyPrivacySettings
        )
      }
      this.byMyPrivacySettings == b.byMyPrivacySettings
    }
    else -> {
      assertUserStatus_6492acaf()
      throw unsupported(this)
    }
  }
}

fun VectorPathCommand?.equalsTo(other: VectorPathCommand?): Boolean = this.safeEqualsTo(other) { b ->
  when (this.constructor) {
    VectorPathCommandCubicBezierCurve.CONSTRUCTOR -> {
      require(this is VectorPathCommandCubicBezierCurve && b is VectorPathCommandCubicBezierCurve)
      if (COMPILE_CHECK) {
        VectorPathCommandCubicBezierCurve(
          this.startControlPoint,
          this.endControlPoint,
          this.endPoint
        )
      }
      this.startControlPoint.equalsTo(b.startControlPoint) &&
      this.endControlPoint.equalsTo(b.endControlPoint) &&
      this.endPoint.equalsTo(b.endPoint)
    }
    VectorPathCommandLine.CONSTRUCTOR -> {
      require(this is VectorPathCommandLine && b is VectorPathCommandLine)
      if (COMPILE_CHECK) {
        VectorPathCommandLine(
          this.endPoint
        )
      }
      this.endPoint.equalsTo(b.endPoint)
    }
    else -> {
      assertVectorPathCommand_4e60caf3()
      throw unsupported(this)
    }
  }
}

fun Array<VectorPathCommand>?.equalsTo(other: Array<VectorPathCommand>?): Boolean = 
  this.contentEqualsOrEmpty(other, VectorPathCommand::equalsTo)
fun WebAppOpenMode?.equalsTo(other: WebAppOpenMode?): Boolean = this.safeEqualsTo(other) { _ ->
  when (this.constructor) {
    WebAppOpenModeCompact.CONSTRUCTOR,
    WebAppOpenModeFullScreen.CONSTRUCTOR,
    WebAppOpenModeFullSize.CONSTRUCTOR ->
      true // nothing to compare
    else -> {
      assertWebAppOpenMode_b354c84f()
      throw unsupported(this)
    }
  }
}
