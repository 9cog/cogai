.class public final Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public feedback:Ljava/lang/Object;

.field public id:Ljava/lang/String;

.field public interactionContext:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;

.field public suggestionAction:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;

.field public timestampMs:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lfrg;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Lfrg;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 8
    .line 9
    return-void
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->readFromParcel(Landroid/os/Parcel;)V

    return-void
.end method

.method public static create()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method private readFromParcel(Landroid/os/Parcel;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x6

    .line 16
    if-ne v0, v2, :cond_1

    .line 17
    .line 18
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 25
    .line 26
    move v0, v2

    .line 27
    :cond_1
    const/4 v2, 0x7

    .line 28
    if-ne v0, v2, :cond_2

    .line 29
    .line 30
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 37
    .line 38
    move v0, v2

    .line 39
    :cond_2
    const/16 v2, 0x8

    .line 40
    .line 41
    if-ne v0, v2, :cond_3

    .line 42
    .line 43
    sget-object v2, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 44
    .line 45
    invoke-interface {v2, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iput-object v2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 50
    .line 51
    :cond_3
    const/16 v2, 0x9

    .line 52
    .line 53
    if-ne v0, v2, :cond_4

    .line 54
    .line 55
    sget-object v2, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 56
    .line 57
    invoke-interface {v2, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iput-object v2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 62
    .line 63
    :cond_4
    const/16 v2, 0xa

    .line 64
    .line 65
    if-ne v0, v2, :cond_5

    .line 66
    .line 67
    sget-object v2, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 68
    .line 69
    invoke-interface {v2, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iput-object v2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 74
    .line 75
    :cond_5
    const/16 v2, 0xb

    .line 76
    .line 77
    if-ne v0, v2, :cond_6

    .line 78
    .line 79
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 80
    .line 81
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 86
    .line 87
    :cond_6
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_7

    .line 92
    .line 93
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->id:Ljava/lang/String;

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_7
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->id:Ljava/lang/String;

    .line 101
    .line 102
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readLong()J

    .line 103
    .line 104
    .line 105
    move-result-wide v2

    .line 106
    iput-wide v2, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->timestampMs:J

    .line 107
    .line 108
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-nez v0, :cond_8

    .line 113
    .line 114
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->suggestionAction:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_8
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 118
    .line 119
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;

    .line 124
    .line 125
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->suggestionAction:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;

    .line 126
    .line 127
    :goto_2
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-nez v0, :cond_9

    .line 132
    .line 133
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->interactionContext:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;

    .line 134
    .line 135
    return-void

    .line 136
    :cond_9
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 137
    .line 138
    invoke-interface {v0, p1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    check-cast p1, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;

    .line 143
    .line 144
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->interactionContext:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;

    .line 145
    .line 146
    return-void
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method


# virtual methods
.method public describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public getActionFeedback()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 9
    .line 10
    const-string v0, "this.feedback is null."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
    .line 16
    .line 17
    .line 18
.end method

.method public getActionGroupFeedback()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 9
    .line 10
    const-string v0, "this.feedback is null."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
    .line 16
    .line 17
    .line 18
.end method

.method public getOverviewFeedback()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 9
    .line 10
    const-string v0, "this.feedback is null."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
    .line 16
    .line 17
    .line 18
.end method

.method public getScreenshotFeedback()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 9
    .line 10
    const-string v0, "this.feedback is null."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
    .line 16
    .line 17
    .line 18
.end method

.method public getSelectionFeedback()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 9
    .line 10
    const-string v0, "this.feedback is null."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
    .line 16
    .line 17
    .line 18
.end method

.method public getTaskSnapshotFeedback()Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 9
    .line 10
    const-string v0, "this.feedback is null."

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
    .line 16
    .line 17
    .line 18
.end method

.method public hasActionFeedback()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;

    .line 4
    .line 5
    return p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public hasActionGroupFeedback()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;

    .line 4
    .line 5
    return p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public hasOverviewFeedback()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;

    .line 4
    .line 5
    return p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public hasScreenshotFeedback()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;

    .line 4
    .line 5
    return p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public hasSelectionFeedback()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;

    .line 4
    .line 5
    return p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public hasTaskSnapshotFeedback()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;

    .line 4
    .line 5
    return p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 15
    .line 16
    instance-of v0, v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x6

    .line 21
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;

    .line 27
    .line 28
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;->writeToParcel(Landroid/os/Parcel;I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 32
    .line 33
    instance-of v0, v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    const/4 v0, 0x7

    .line 38
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;

    .line 44
    .line 45
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;->writeToParcel(Landroid/os/Parcel;I)V

    .line 46
    .line 47
    .line 48
    :cond_2
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 49
    .line 50
    instance-of v0, v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    const/16 v0, 0x8

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;

    .line 62
    .line 63
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;->writeToParcel(Landroid/os/Parcel;I)V

    .line 64
    .line 65
    .line 66
    :cond_3
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 67
    .line 68
    instance-of v0, v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;

    .line 69
    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    const/16 v0, 0x9

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;

    .line 80
    .line 81
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;->writeToParcel(Landroid/os/Parcel;I)V

    .line 82
    .line 83
    .line 84
    :cond_4
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 85
    .line 86
    instance-of v0, v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;

    .line 87
    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    const/16 v0, 0xa

    .line 91
    .line 92
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;

    .line 98
    .line 99
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;->writeToParcel(Landroid/os/Parcel;I)V

    .line 100
    .line 101
    .line 102
    :cond_5
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 103
    .line 104
    instance-of v0, v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;

    .line 105
    .line 106
    if-eqz v0, :cond_6

    .line 107
    .line 108
    const/16 v0, 0xb

    .line 109
    .line 110
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 111
    .line 112
    .line 113
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->feedback:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;

    .line 116
    .line 117
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;->writeToParcel(Landroid/os/Parcel;I)V

    .line 118
    .line 119
    .line 120
    :cond_6
    :goto_0
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->id:Ljava/lang/String;

    .line 121
    .line 122
    if-nez v0, :cond_7

    .line 123
    .line 124
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 125
    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_7
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->id:Ljava/lang/String;

    .line 132
    .line 133
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :goto_1
    iget-wide v3, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->timestampMs:J

    .line 137
    .line 138
    invoke-virtual {p1, v3, v4}, Landroid/os/Parcel;->writeLong(J)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->suggestionAction:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;

    .line 142
    .line 143
    if-nez v0, :cond_8

    .line 144
    .line 145
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_8
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->suggestionAction:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;

    .line 153
    .line 154
    invoke-virtual {v0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;->writeToParcel(Landroid/os/Parcel;I)V

    .line 155
    .line 156
    .line 157
    :goto_2
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->interactionContext:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;

    .line 158
    .line 159
    if-nez v0, :cond_9

    .line 160
    .line 161
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :cond_9
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeByte(B)V

    .line 166
    .line 167
    .line 168
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;->interactionContext:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;

    .line 169
    .line 170
    invoke-virtual {p0, p1, p2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/InteractionContextParcelables$InteractionContext;->writeToParcel(Landroid/os/Parcel;I)V

    .line 171
    .line 172
    .line 173
    return-void
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
