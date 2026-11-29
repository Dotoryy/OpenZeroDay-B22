package net.minecraft.client.stream;

import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tv.twitch.AuthToken;
import tv.twitch.Core;
import tv.twitch.ErrorCode;
import tv.twitch.StandardCoreAPI;
import tv.twitch.chat.Chat;
import tv.twitch.chat.ChatBadgeData;
import tv.twitch.chat.ChatChannelInfo;
import tv.twitch.chat.ChatEmoticonData;
import tv.twitch.chat.ChatEvent;
import tv.twitch.chat.ChatRawMessage;
import tv.twitch.chat.ChatTokenizationOption;
import tv.twitch.chat.ChatTokenizedMessage;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.IChatAPIListener;
import tv.twitch.chat.IChatChannelListener;
import tv.twitch.chat.StandardChatAPI;

public class ChatController
{
    private static final Logger LOGGER = LogManager.getLogger();
    protected ChatController.ChatListener chatListener = null;
    protected String textValue = "";
    protected String textValue2 = "";
    protected String textValue3 = "";
    protected Core core = null;
    protected Chat chat = null;
    protected ChatController.ChatState chatState = ChatController.ChatState.Uninitialized;
    protected AuthToken authToken = new AuthToken();
    protected HashMap<String, ChatController.ChatChannelListener> entryMap = new HashMap();
    protected int intValue = 128;
    protected ChatController.EnumEmoticonMode enumEmoticonMode = ChatController.EnumEmoticonMode.None;
    protected ChatController.EnumEmoticonMode enumEmoticonMode2 = ChatController.EnumEmoticonMode.None;
    protected ChatEmoticonData chatEmoticonData = null;
    protected int intValue2 = 500;
    protected int intValue3 = 2000;
    protected IChatAPIListener iChatAPIListener = new IChatAPIListener()
    {
        public void chatInitializationCallback(ErrorCode p_chatInitializationCallback_1_)
        {
            if (ErrorCode.succeeded(p_chatInitializationCallback_1_))
            {
                ChatController.this.chat.setMessageFlushInterval(ChatController.this.intValue2);
                ChatController.this.chat.setUserChangeEventInterval(ChatController.this.intValue3);
                ChatController.this.handleAction9();
                ChatController.this.applyChatControllerChatState2(ChatController.ChatState.Initialized);
            }
            else
            {
                ChatController.this.applyChatControllerChatState2(ChatController.ChatState.Uninitialized);
            }

            try
            {
                if (ChatController.this.chatListener != null)
                {
                    ChatController.this.chatListener.applyErrorCode4(p_chatInitializationCallback_1_);
                }
            }
            catch (Exception exception)
            {
                ChatController.this.applyString10(exception.toString());
            }
        }
        public void chatShutdownCallback(ErrorCode p_chatShutdownCallback_1_)
        {
            if (ErrorCode.succeeded(p_chatShutdownCallback_1_))
            {
                ErrorCode errorcode = ChatController.this.core.shutdown();

                if (ErrorCode.failed(errorcode))
                {
                    String s = ErrorCode.getString(errorcode);
                    ChatController.this.applyString10(String.format("Error shutting down the Twitch sdk: %s", new Object[] {s}));
                }

                ChatController.this.applyChatControllerChatState2(ChatController.ChatState.Uninitialized);
            }
            else
            {
                ChatController.this.applyChatControllerChatState2(ChatController.ChatState.Initialized);
                ChatController.this.applyString10(String.format("Error shutting down Twith chat: %s", new Object[] {p_chatShutdownCallback_1_}));
            }

            try
            {
                if (ChatController.this.chatListener != null)
                {
                    ChatController.this.chatListener.applyErrorCode5(p_chatShutdownCallback_1_);
                }
            }
            catch (Exception exception)
            {
                ChatController.this.applyString10(exception.toString());
            }
        }
        public void chatEmoticonDataDownloadCallback(ErrorCode p_chatEmoticonDataDownloadCallback_1_)
        {
            if (ErrorCode.succeeded(p_chatEmoticonDataDownloadCallback_1_))
            {
                ChatController.this.handleAction10();
            }
        }
    };

    public void applyChatControllerChatListener(ChatController.ChatListener chatListener)
    {
        this.chatListener = chatListener;
    }

    public void applyAuthToken(AuthToken authToken)
    {
        this.authToken = authToken;
    }

    public void applyString8(String textValue2)
    {
        this.textValue2 = textValue2;
    }

    public void applyString9(String textValue)
    {
        this.textValue = textValue;
    }

    public ChatController.ChatState getChatState()
    {
        return this.chatState;
    }

    public boolean checkString2(String str)
    {
        if (!this.entryMap.containsKey(str))
        {
            return false;
        }
        else
        {
            ChatController.ChatChannelListener chatcontroller$chatchannellistener = (ChatController.ChatChannelListener)this.entryMap.get(str);
            return chatcontroller$chatchannellistener.getEnumChannelState() == ChatController.EnumChannelState.Connected;
        }
    }

    public ChatController.EnumChannelState computeChatControllerEnumChannelStateFromString(String str)
    {
        if (!this.entryMap.containsKey(str))
        {
            return ChatController.EnumChannelState.Disconnected;
        }
        else
        {
            ChatController.ChatChannelListener chatcontroller$chatchannellistener = (ChatController.ChatChannelListener)this.entryMap.get(str);
            return chatcontroller$chatchannellistener.getEnumChannelState();
        }
    }

    public ChatController()
    {
        this.core = Core.getInstance();

        if (this.core == null)
        {
            this.core = new Core(new StandardCoreAPI());
        }

        this.chat = new Chat(new StandardChatAPI());
    }

    public boolean checkState2()
    {
        if (this.chatState != ChatController.ChatState.Uninitialized)
        {
            return false;
        }
        else
        {
            this.applyChatControllerChatState2(ChatController.ChatState.Initializing);
            ErrorCode errorcode = this.core.initialize(this.textValue2, (String)null);

            if (ErrorCode.failed(errorcode))
            {
                this.applyChatControllerChatState2(ChatController.ChatState.Uninitialized);
                String s1 = ErrorCode.getString(errorcode);
                this.applyString10(String.format("Error initializing Twitch sdk: %s", new Object[] {s1}));
                return false;
            }
            else
            {
                this.enumEmoticonMode2 = this.enumEmoticonMode;
                HashSet<ChatTokenizationOption> hashset = new HashSet();

                switch (this.enumEmoticonMode)
                {
                    case None:
                        hashset.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_NONE);
                        break;

                    case Url:
                        hashset.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_EMOTICON_URLS);
                        break;

                    case TextureAtlas:
                        hashset.add(ChatTokenizationOption.TTV_CHAT_TOKENIZATION_OPTION_EMOTICON_TEXTURES);
                }

                errorcode = this.chat.initialize(hashset, this.iChatAPIListener);

                if (ErrorCode.failed(errorcode))
                {
                    this.core.shutdown();
                    this.applyChatControllerChatState2(ChatController.ChatState.Uninitialized);
                    String s = ErrorCode.getString(errorcode);
                    this.applyString10(String.format("Error initializing Twitch chat: %s", new Object[] {s}));
                    return false;
                }
                else
                {
                    this.applyChatControllerChatState2(ChatController.ChatState.Initialized);
                    return true;
                }
            }
        }
    }

    public boolean checkString3(String str)
    {
        return this.checkString4(str, false);
    }

    protected boolean checkString4(String str, boolean enabled)
    {
        if (this.chatState != ChatController.ChatState.Initialized)
        {
            return false;
        }
        else if (this.entryMap.containsKey(str))
        {
            this.applyString10("Already in channel: " + str);
            return false;
        }
        else if (str != null && !str.equals(""))
        {
            ChatController.ChatChannelListener chatcontroller$chatchannellistener = new ChatController.ChatChannelListener(str);
            this.entryMap.put(str, chatcontroller$chatchannellistener);
            boolean flag = chatcontroller$chatchannellistener.checkFlag(enabled);

            if (!flag)
            {
                this.entryMap.remove(str);
            }

            return flag;
        }
        else
        {
            return false;
        }
    }

    public boolean checkString5(String str)
    {
        if (this.chatState != ChatController.ChatState.Initialized)
        {
            return false;
        }
        else if (!this.entryMap.containsKey(str))
        {
            this.applyString10("Not in channel: " + str);
            return false;
        }
        else
        {
            ChatController.ChatChannelListener chatcontroller$chatchannellistener = (ChatController.ChatChannelListener)this.entryMap.get(str);
            return chatcontroller$chatchannellistener.checkState();
        }
    }

    public boolean checkState3()
    {
        if (this.chatState != ChatController.ChatState.Initialized)
        {
            return false;
        }
        else
        {
            ErrorCode errorcode = this.chat.shutdown();

            if (ErrorCode.failed(errorcode))
            {
                String s = ErrorCode.getString(errorcode);
                this.applyString10(String.format("Error shutting down chat: %s", new Object[] {s}));
                return false;
            }
            else
            {
                this.handleAction11();
                this.applyChatControllerChatState2(ChatController.ChatState.ShuttingDown);
                return true;
            }
        }
    }

    public void handleAction7()
    {
        if (this.getChatState() != ChatController.ChatState.Uninitialized)
        {
            this.checkState3();

            if (this.getChatState() == ChatController.ChatState.ShuttingDown)
            {
                while (this.getChatState() != ChatController.ChatState.Uninitialized)
                {
                    try
                    {
                        Thread.sleep(200L);
                        this.handleAction8();
                    }
                    catch (InterruptedException interruptedexception)
                    {
                        ;
                    }
                }
            }
        }
    }

    public void handleAction8()
    {
        if (this.chatState != ChatController.ChatState.Uninitialized)
        {
            ErrorCode errorcode = this.chat.flushEvents();

            if (ErrorCode.failed(errorcode))
            {
                String s = ErrorCode.getString(errorcode);
                this.applyString10(String.format("Error flushing chat events: %s", new Object[] {s}));
            }
        }
    }

    public boolean checkString6(String str, String str2)
    {
        if (this.chatState != ChatController.ChatState.Initialized)
        {
            return false;
        }
        else if (!this.entryMap.containsKey(str))
        {
            this.applyString10("Not in channel: " + str);
            return false;
        }
        else
        {
            ChatController.ChatChannelListener chatcontroller$chatchannellistener = (ChatController.ChatChannelListener)this.entryMap.get(str);
            return chatcontroller$chatchannellistener.checkString(str2);
        }
    }

    protected void applyChatControllerChatState2(ChatController.ChatState chatState)
    {
        if (chatState != this.chatState)
        {
            this.chatState = chatState;

            try
            {
                if (this.chatListener != null)
                {
                    this.chatListener.applyChatControllerChatState(chatState);
                }
            }
            catch (Exception exception)
            {
                this.applyString10(exception.toString());
            }
        }
    }

    protected void handleAction9()
    {
        if (this.enumEmoticonMode2 != ChatController.EnumEmoticonMode.None)
        {
            if (this.chatEmoticonData == null)
            {
                ErrorCode errorcode = this.chat.downloadEmoticonData();

                if (ErrorCode.failed(errorcode))
                {
                    String s = ErrorCode.getString(errorcode);
                    this.applyString10(String.format("Error trying to download emoticon data: %s", new Object[] {s}));
                }
            }
        }
    }

    protected void handleAction10()
    {
        if (this.chatEmoticonData == null)
        {
            this.chatEmoticonData = new ChatEmoticonData();
            ErrorCode errorcode = this.chat.getEmoticonData(this.chatEmoticonData);

            if (ErrorCode.succeeded(errorcode))
            {
                try
                {
                    if (this.chatListener != null)
                    {
                        this.chatListener.handleAction5();
                    }
                }
                catch (Exception exception)
                {
                    this.applyString10(exception.toString());
                }
            }
            else
            {
                this.applyString10("Error preparing emoticon data: " + ErrorCode.getString(errorcode));
            }
        }
    }

    protected void handleAction11()
    {
        if (this.chatEmoticonData != null)
        {
            ErrorCode errorcode = this.chat.clearEmoticonData();

            if (ErrorCode.succeeded(errorcode))
            {
                this.chatEmoticonData = null;

                try
                {
                    if (this.chatListener != null)
                    {
                        this.chatListener.handleAction6();
                    }
                }
                catch (Exception exception)
                {
                    this.applyString10(exception.toString());
                }
            }
            else
            {
                this.applyString10("Error clearing emoticon data: " + ErrorCode.getString(errorcode));
            }
        }
    }

    protected void applyString10(String str)
    {
        LOGGER.error(TwitchStream.STREAM_MARKER, "[Chat controller] {}", new Object[] {str});
    }

    public class ChatChannelListener implements IChatChannelListener
    {
        protected String textValue = null;
        protected boolean enabledFlag = false;
        protected ChatController.EnumChannelState enumChannelState = ChatController.EnumChannelState.Created;
        protected List<ChatUserInfo> itemList = Lists.<ChatUserInfo>newArrayList();
        protected LinkedList<ChatRawMessage> linkedList = new LinkedList();
        protected LinkedList<ChatTokenizedMessage> linkedList2 = new LinkedList();
        protected ChatBadgeData chatBadgeData = null;

        public ChatChannelListener(String textValue)
        {
            this.textValue = textValue;
        }

        public ChatController.EnumChannelState getEnumChannelState()
        {
            return this.enumChannelState;
        }

        public boolean checkFlag(boolean enabledFlag)
        {
            this.enabledFlag = enabledFlag;
            ErrorCode errorcode = ErrorCode.TTV_EC_SUCCESS;

            if (enabledFlag)
            {
                errorcode = ChatController.this.chat.connectAnonymous(this.textValue, this);
            }
            else
            {
                errorcode = ChatController.this.chat.connect(this.textValue, ChatController.this.textValue, ChatController.this.authToken.data, this);
            }

            if (ErrorCode.failed(errorcode))
            {
                String s = ErrorCode.getString(errorcode);
                ChatController.this.applyString10(String.format("Error connecting: %s", new Object[] {s}));
                this.applyString3(this.textValue);
                return false;
            }
            else
            {
                this.applyChatControllerEnumChannelState(ChatController.EnumChannelState.Connecting);
                this.handleAction();
                return true;
            }
        }

        public boolean checkState()
        {
            switch (this.enumChannelState)
            {
                case Connected:
                case Connecting:
                    ErrorCode errorcode = ChatController.this.chat.disconnect(this.textValue);

                    if (ErrorCode.failed(errorcode))
                    {
                        String s = ErrorCode.getString(errorcode);
                        ChatController.this.applyString10(String.format("Error disconnecting: %s", new Object[] {s}));
                        return false;
                    }

                    this.applyChatControllerEnumChannelState(ChatController.EnumChannelState.Disconnecting);
                    return true;

                case Created:
                case Disconnected:
                case Disconnecting:
                default:
                    return false;
            }
        }

        protected void applyChatControllerEnumChannelState(ChatController.EnumChannelState enumChannelState)
        {
            if (enumChannelState != this.enumChannelState)
            {
                this.enumChannelState = enumChannelState;
            }
        }

        public void applyString(String str)
        {
            if (ChatController.this.enumEmoticonMode2 == ChatController.EnumEmoticonMode.None)
            {
                this.linkedList.clear();
                this.linkedList2.clear();
            }
            else
            {
                if (this.linkedList.size() > 0)
                {
                    ListIterator<ChatRawMessage> listiterator = this.linkedList.listIterator();

                    while (listiterator.hasNext())
                    {
                        ChatRawMessage chatrawmessage = (ChatRawMessage)listiterator.next();

                        if (chatrawmessage.userName.equals(str))
                        {
                            listiterator.remove();
                        }
                    }
                }

                if (this.linkedList2.size() > 0)
                {
                    ListIterator<ChatTokenizedMessage> listiterator1 = this.linkedList2.listIterator();

                    while (listiterator1.hasNext())
                    {
                        ChatTokenizedMessage chattokenizedmessage = (ChatTokenizedMessage)listiterator1.next();

                        if (chattokenizedmessage.displayName.equals(str))
                        {
                            listiterator1.remove();
                        }
                    }
                }
            }

            try
            {
                if (ChatController.this.chatListener != null)
                {
                    ChatController.this.chatListener.processString4(this.textValue, str);
                }
            }
            catch (Exception exception)
            {
                ChatController.this.applyString10(exception.toString());
            }
        }

        public boolean checkString(String str)
        {
            if (this.enumChannelState != ChatController.EnumChannelState.Connected)
            {
                return false;
            }
            else
            {
                ErrorCode errorcode = ChatController.this.chat.sendMessage(this.textValue, str);

                if (ErrorCode.failed(errorcode))
                {
                    String s = ErrorCode.getString(errorcode);
                    ChatController.this.applyString10(String.format("Error sending chat message: %s", new Object[] {s}));
                    return false;
                }
                else
                {
                    return true;
                }
            }
        }

        protected void handleAction()
        {
            if (ChatController.this.enumEmoticonMode2 != ChatController.EnumEmoticonMode.None)
            {
                if (this.chatBadgeData == null)
                {
                    ErrorCode errorcode = ChatController.this.chat.downloadBadgeData(this.textValue);

                    if (ErrorCode.failed(errorcode))
                    {
                        String s = ErrorCode.getString(errorcode);
                        ChatController.this.applyString10(String.format("Error trying to download badge data: %s", new Object[] {s}));
                    }
                }
            }
        }

        protected void handleAction2()
        {
            if (this.chatBadgeData == null)
            {
                this.chatBadgeData = new ChatBadgeData();
                ErrorCode errorcode = ChatController.this.chat.getBadgeData(this.textValue, this.chatBadgeData);

                if (ErrorCode.succeeded(errorcode))
                {
                    try
                    {
                        if (ChatController.this.chatListener != null)
                        {
                            ChatController.this.chatListener.applyString6(this.textValue);
                        }
                    }
                    catch (Exception exception)
                    {
                        ChatController.this.applyString10(exception.toString());
                    }
                }
                else
                {
                    ChatController.this.applyString10("Error preparing badge data: " + ErrorCode.getString(errorcode));
                }
            }
        }

        protected void handleAction3()
        {
            if (this.chatBadgeData != null)
            {
                ErrorCode errorcode = ChatController.this.chat.clearBadgeData(this.textValue);

                if (ErrorCode.succeeded(errorcode))
                {
                    this.chatBadgeData = null;

                    try
                    {
                        if (ChatController.this.chatListener != null)
                        {
                            ChatController.this.chatListener.applyString7(this.textValue);
                        }
                    }
                    catch (Exception exception)
                    {
                        ChatController.this.applyString10(exception.toString());
                    }
                }
                else
                {
                    ChatController.this.applyString10("Error releasing badge data: " + ErrorCode.getString(errorcode));
                }
            }
        }

        protected void applyString2(String str)
        {
            try
            {
                if (ChatController.this.chatListener != null)
                {
                    ChatController.this.chatListener.applyString4(str);
                }
            }
            catch (Exception exception)
            {
                ChatController.this.applyString10(exception.toString());
            }
        }

        protected void applyString3(String str)
        {
            try
            {
                if (ChatController.this.chatListener != null)
                {
                    ChatController.this.chatListener.applyString5(str);
                }
            }
            catch (Exception exception)
            {
                ChatController.this.applyString10(exception.toString());
            }
        }

        private void handleAction4()
        {
            if (this.enumChannelState != ChatController.EnumChannelState.Disconnected)
            {
                this.applyChatControllerEnumChannelState(ChatController.EnumChannelState.Disconnected);
                this.applyString3(this.textValue);
                this.handleAction3();
            }
        }

        public void chatStatusCallback(String p_chatStatusCallback_1_, ErrorCode p_chatStatusCallback_2_)
        {
            if (!ErrorCode.succeeded(p_chatStatusCallback_2_))
            {
                ChatController.this.entryMap.remove(p_chatStatusCallback_1_);
                this.handleAction4();
            }
        }

        public void chatChannelMembershipCallback(String p_chatChannelMembershipCallback_1_, ChatEvent p_chatChannelMembershipCallback_2_, ChatChannelInfo p_chatChannelMembershipCallback_3_)
        {
            switch (p_chatChannelMembershipCallback_2_)
            {
                case TTV_CHAT_JOINED_CHANNEL:
                    this.applyChatControllerEnumChannelState(ChatController.EnumChannelState.Connected);
                    this.applyString2(p_chatChannelMembershipCallback_1_);
                    break;

                case TTV_CHAT_LEFT_CHANNEL:
                    this.handleAction4();
            }
        }

        public void chatChannelUserChangeCallback(String p_chatChannelUserChangeCallback_1_, ChatUserInfo[] p_chatChannelUserChangeCallback_2_, ChatUserInfo[] p_chatChannelUserChangeCallback_3_, ChatUserInfo[] p_chatChannelUserChangeCallback_4_)
        {
            for (int i = 0; i < p_chatChannelUserChangeCallback_3_.length; ++i)
            {
                int j = this.itemList.indexOf(p_chatChannelUserChangeCallback_3_[i]);

                if (j >= 0)
                {
                    this.itemList.remove(j);
                }
            }

            for (int k = 0; k < p_chatChannelUserChangeCallback_4_.length; ++k)
            {
                int i1 = this.itemList.indexOf(p_chatChannelUserChangeCallback_4_[k]);

                if (i1 >= 0)
                {
                    this.itemList.remove(i1);
                }

                this.itemList.add(p_chatChannelUserChangeCallback_4_[k]);
            }

            for (int l = 0; l < p_chatChannelUserChangeCallback_2_.length; ++l)
            {
                this.itemList.add(p_chatChannelUserChangeCallback_2_[l]);
            }

            try
            {
                if (ChatController.this.chatListener != null)
                {
                    ChatController.this.chatListener.processString3(this.textValue, p_chatChannelUserChangeCallback_2_, p_chatChannelUserChangeCallback_3_, p_chatChannelUserChangeCallback_4_);
                }
            }
            catch (Exception exception)
            {
                ChatController.this.applyString10(exception.toString());
            }
        }

        public void chatChannelRawMessageCallback(String p_chatChannelRawMessageCallback_1_, ChatRawMessage[] p_chatChannelRawMessageCallback_2_)
        {
            for (int i = 0; i < p_chatChannelRawMessageCallback_2_.length; ++i)
            {
                this.linkedList.addLast(p_chatChannelRawMessageCallback_2_[i]);
            }

            try
            {
                if (ChatController.this.chatListener != null)
                {
                    ChatController.this.chatListener.processString2(this.textValue, p_chatChannelRawMessageCallback_2_);
                }
            }
            catch (Exception exception)
            {
                ChatController.this.applyString10(exception.toString());
            }

            while (this.linkedList.size() > ChatController.this.intValue)
            {
                this.linkedList.removeFirst();
            }
        }

        public void chatChannelTokenizedMessageCallback(String p_chatChannelTokenizedMessageCallback_1_, ChatTokenizedMessage[] p_chatChannelTokenizedMessageCallback_2_)
        {
            for (int i = 0; i < p_chatChannelTokenizedMessageCallback_2_.length; ++i)
            {
                this.linkedList2.addLast(p_chatChannelTokenizedMessageCallback_2_[i]);
            }

            try
            {
                if (ChatController.this.chatListener != null)
                {
                    ChatController.this.chatListener.processString(this.textValue, p_chatChannelTokenizedMessageCallback_2_);
                }
            }
            catch (Exception exception)
            {
                ChatController.this.applyString10(exception.toString());
            }

            while (this.linkedList2.size() > ChatController.this.intValue)
            {
                this.linkedList2.removeFirst();
            }
        }

        public void chatClearCallback(String p_chatClearCallback_1_, String p_chatClearCallback_2_)
        {
            this.applyString(p_chatClearCallback_2_);
        }

        public void chatBadgeDataDownloadCallback(String p_chatBadgeDataDownloadCallback_1_, ErrorCode p_chatBadgeDataDownloadCallback_2_)
        {
            if (ErrorCode.succeeded(p_chatBadgeDataDownloadCallback_2_))
            {
                this.handleAction2();
            }
        }
    }

    public interface ChatListener
    {
        void applyErrorCode4(ErrorCode errorCode);

        void applyErrorCode5(ErrorCode errorCode);

        void handleAction5();

        void handleAction6();

        void applyChatControllerChatState(ChatController.ChatState chatState);

        void processString(String str, ChatTokenizedMessage[] chatTokenizedMessageArray);

        void processString2(String str, ChatRawMessage[] chatRawMessageArray);

        void processString3(String str, ChatUserInfo[] chatUserInfoArray, ChatUserInfo[] chatUserInfoArray2, ChatUserInfo[] chatUserInfoArray3);

        void applyString4(String str);

        void applyString5(String str);

        void processString4(String str, String str2);

        void applyString6(String str);

        void applyString7(String str);
    }

    public static enum ChatState
    {
        Uninitialized,
        Initializing,
        Initialized,
        ShuttingDown;
    }

    public static enum EnumChannelState
    {
        Created,
        Connecting,
        Connected,
        Disconnecting,
        Disconnected;
    }

    public static enum EnumEmoticonMode
    {
        None,
        Url,
        TextureAtlas;
    }
}
