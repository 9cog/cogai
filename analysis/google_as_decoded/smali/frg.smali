.class public final Lfrg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# instance fields
.field private final synthetic a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lfrg;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.end method


# virtual methods
.method public final synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget p0, p0, Lfrg;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;-><init>(Landroid/os/Parcel;)V

    .line 9
    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_0
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_1
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback$SelectionType;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback$SelectionType;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :pswitch_2
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback$SelectionInteraction;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback$SelectionInteraction;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :pswitch_3
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;

    .line 28
    .line 29
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;-><init>(Landroid/os/Parcel;)V

    .line 30
    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_4
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionDetail;

    .line 34
    .line 35
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionDetail;-><init>(Landroid/os/Parcel;)V

    .line 36
    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_5
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOpStatus;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOpStatus;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0

    .line 44
    :pswitch_6
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOpFeedback;

    .line 45
    .line 46
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOpFeedback;-><init>(Landroid/os/Parcel;)V

    .line 47
    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_7
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOp;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOp;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :pswitch_8
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;

    .line 56
    .line 57
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;-><init>(Landroid/os/Parcel;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_9
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotActionFeedback;

    .line 62
    .line 63
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotActionFeedback;-><init>(Landroid/os/Parcel;)V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_a
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback$OverviewInteraction;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback$OverviewInteraction;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0

    .line 72
    :pswitch_b
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;

    .line 73
    .line 74
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;-><init>(Landroid/os/Parcel;)V

    .line 75
    .line 76
    .line 77
    return-object p0

    .line 78
    :pswitch_c
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$FeedbackBatch;

    .line 79
    .line 80
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$FeedbackBatch;-><init>(Landroid/os/Parcel;)V

    .line 81
    .line 82
    .line 83
    return-object p0

    .line 84
    :pswitch_d
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;

    .line 85
    .line 86
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;-><init>(Landroid/os/Parcel;)V

    .line 87
    .line 88
    .line 89
    return-object p0

    .line 90
    :pswitch_e
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionMenuItem$ActionMenuItemDisplayMode;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionMenuItem$ActionMenuItemDisplayMode;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :pswitch_f
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionMenuItem;

    .line 96
    .line 97
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionMenuItem;-><init>(Landroid/os/Parcel;)V

    .line 98
    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_10
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    :pswitch_11
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;

    .line 107
    .line 108
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;-><init>(Landroid/os/Parcel;)V

    .line 109
    .line 110
    .line 111
    return-object p0

    .line 112
    :pswitch_12
    new-instance p0, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;

    .line 113
    .line 114
    invoke-direct {p0, p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;-><init>(Landroid/os/Parcel;)V

    .line 115
    .line 116
    .line 117
    return-object p0

    .line 118
    :pswitch_13
    invoke-static {p1}, Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback$ActionInteraction;->create(Landroid/os/Parcel;)Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback$ActionInteraction;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0

    .line 123
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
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

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    iget p0, p0, Lfrg;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$TaskSnapshotFeedback;

    .line 7
    .line 8
    return-object p0

    .line 9
    :pswitch_0
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SuggestionAction;

    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_1
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback$SelectionType;

    .line 13
    .line 14
    return-object p0

    .line 15
    :pswitch_2
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback$SelectionInteraction;

    .line 16
    .line 17
    return-object p0

    .line 18
    :pswitch_3
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionFeedback;

    .line 19
    .line 20
    return-object p0

    .line 21
    :pswitch_4
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$SelectionDetail;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_5
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOpStatus;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_6
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOpFeedback;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_7
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotOp;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_8
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotFeedback;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_9
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ScreenshotActionFeedback;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_a
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback$OverviewInteraction;

    .line 40
    .line 41
    return-object p0

    .line 42
    :pswitch_b
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$OverviewFeedback;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_c
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$FeedbackBatch;

    .line 46
    .line 47
    return-object p0

    .line 48
    :pswitch_d
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$Feedback;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_e
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionMenuItem$ActionMenuItemDisplayMode;

    .line 52
    .line 53
    return-object p0

    .line 54
    :pswitch_f
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionMenuItem;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_10
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback$ActionGroupInteraction;

    .line 58
    .line 59
    return-object p0

    .line 60
    :pswitch_11
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionGroupFeedback;

    .line 61
    .line 62
    return-object p0

    .line 63
    :pswitch_12
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback;

    .line 64
    .line 65
    return-object p0

    .line 66
    :pswitch_13
    new-array p0, p1, [Lcom/google/android/apps/miphone/aiai/matchmaker/overview/api/generated/FeedbackParcelables$ActionFeedback$ActionInteraction;

    .line 67
    .line 68
    return-object p0

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
