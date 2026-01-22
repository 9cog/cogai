.class public final enum Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;
.super Ljava/lang/Enum;
.source "PG"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field private static final synthetic $VALUES:[Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

.field public static final enum ACTION_GROUP_ACTION_UNKNOWN:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

.field public static final enum ACTION_GROUP_DISMISSED:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

.field public static final enum ACTION_GROUP_EXPANDED:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

.field public static final enum ACTION_GROUP_SHOWN:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

.field public static final CREATOR:Landroid/os/Parcelable$Creator;


# instance fields
.field public final value:I


# direct methods
.method private static synthetic $values()[Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;
    .locals 4

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_ACTION_UNKNOWN:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_SHOWN:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 4
    .line 5
    sget-object v2, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_DISMISSED:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 6
    .line 7
    sget-object v3, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_EXPANDED:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 2
    .line 3
    const-string v1, "ACTION_GROUP_ACTION_UNKNOWN"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_ACTION_UNKNOWN:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 12
    .line 13
    const-string v1, "ACTION_GROUP_SHOWN"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_SHOWN:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 20
    .line 21
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 22
    .line 23
    const-string v1, "ACTION_GROUP_DISMISSED"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_DISMISSED:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 30
    .line 31
    new-instance v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 32
    .line 33
    const-string v1, "ACTION_GROUP_EXPANDED"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_EXPANDED:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 40
    .line 41
    invoke-static {}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->$values()[Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->$VALUES:[Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 46
    .line 47
    new-instance v0, Lfrg;

    .line 48
    .line 49
    invoke-direct {v0, v2}, Lfrg;-><init>(I)V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 53
    .line 54
    return-void
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->value:I

    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public static create(I)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;
    .locals 2

    if-nez p0, :cond_0

    .line 1
    sget-object p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_ACTION_UNKNOWN:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    return-object p0

    :cond_0
    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    sget-object p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_SHOWN:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    return-object p0

    :cond_1
    const/4 v0, 0x2

    if-ne p0, v0, :cond_2

    sget-object p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_DISMISSED:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    return-object p0

    :cond_2
    const/4 v0, 0x3

    if-ne p0, v0, :cond_3

    .line 2
    sget-object p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->ACTION_GROUP_EXPANDED:Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    return-object p0

    .line 3
    :cond_3
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Invalid value: "

    invoke-static {p0, v1}, La;->ak(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 4
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;
    .locals 0

    .line 5
    invoke-virtual {p0}, Landroid/os/Parcel;->readInt()I

    move-result p0

    .line 6
    invoke-static {p0}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->create(I)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    move-result-object p0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;
    .locals 1

    .line 1
    const-class v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 8
    .line 9
    return-object p0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public static values()[Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->$VALUES:[Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 8
    .line 9
    return-object v0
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

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->value:I

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
