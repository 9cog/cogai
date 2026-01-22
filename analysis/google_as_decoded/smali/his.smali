.class public final Lhis;
.super Lhmw;
.source "PG"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;

.field public static final a:Lhis;


# instance fields
.field final b:I

.field public final c:I

.field public final d:Landroid/app/PendingIntent;

.field public final e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lhis;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lhis;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lhis;->a:Lhis;

    .line 8
    .line 9
    new-instance v0, Lhit;

    .line 10
    .line 11
    invoke-direct {v0}, Lhit;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lhis;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method

.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, v0}, Lhis;-><init>(ILandroid/app/PendingIntent;[B)V

    return-void
.end method

.method public constructor <init>(IILandroid/app/PendingIntent;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhmw;-><init>()V

    iput p1, p0, Lhis;->b:I

    iput p2, p0, Lhis;->c:I

    iput-object p3, p0, Lhis;->d:Landroid/app/PendingIntent;

    iput-object p4, p0, Lhis;->e:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(ILandroid/app/PendingIntent;)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v0}, Lhis;-><init>(ILandroid/app/PendingIntent;[B)V

    return-void
.end method

.method public constructor <init>(ILandroid/app/PendingIntent;[B)V
    .locals 1

    const/4 p3, 0x1

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p3, p1, p2, v0}, Lhis;-><init>(IILandroid/app/PendingIntent;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget v0, p0, Lhis;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lhis;->d:Landroid/app/PendingIntent;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget p0, p0, Lhis;->c:I

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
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

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lhis;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lhis;

    .line 12
    .line 13
    iget v1, p0, Lhis;->c:I

    .line 14
    .line 15
    iget v3, p1, Lhis;->c:I

    .line 16
    .line 17
    if-ne v1, v3, :cond_2

    .line 18
    .line 19
    iget-object v1, p0, Lhis;->d:Landroid/app/PendingIntent;

    .line 20
    .line 21
    iget-object v3, p1, Lhis;->d:Landroid/app/PendingIntent;

    .line 22
    .line 23
    invoke-static {v1, v3}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    iget-object p0, p0, Lhis;->e:Ljava/lang/String;

    .line 30
    .line 31
    iget-object p1, p1, Lhis;->e:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p0, p1}, La;->m(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    return v0

    .line 40
    :cond_2
    return v2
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
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lhis;->c:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lhis;->d:Landroid/app/PendingIntent;

    .line 8
    .line 9
    iget-object p0, p0, Lhis;->e:Ljava/lang/String;

    .line 10
    .line 11
    filled-new-array {v0, v1, p0}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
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
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lhis;->c:I

    .line 7
    .line 8
    const/16 v2, 0x63

    .line 9
    .line 10
    if-eq v1, v2, :cond_1

    .line 11
    .line 12
    const/16 v2, 0x5dc

    .line 13
    .line 14
    if-eq v1, v2, :cond_0

    .line 15
    .line 16
    packed-switch v1, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    packed-switch v1, :pswitch_data_1

    .line 20
    .line 21
    .line 22
    const-string v2, "UNKNOWN_ERROR_CODE("

    .line 23
    .line 24
    const-string v3, ")"

    .line 25
    .line 26
    invoke-static {v1, v2, v3}, La;->ar(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :pswitch_0
    const-string v1, "API_INSTALL_REQUIRED"

    .line 33
    .line 34
    goto/16 :goto_0

    .line 35
    .line 36
    :pswitch_1
    const-string v1, "API_DISABLED_FOR_CONNECTION"

    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :pswitch_2
    const-string v1, "API_DISABLED"

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_3
    const-string v1, "RESOLUTION_ACTIVITY_NOT_FOUND"

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :pswitch_4
    const-string v1, "API_VERSION_UPDATE_REQUIRED"

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :pswitch_5
    const-string v1, "RESTRICTED_PROFILE"

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :pswitch_6
    const-string v1, "SERVICE_MISSING_PERMISSION"

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_7
    const-string v1, "SERVICE_UPDATING"

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_8
    const-string v1, "SIGN_IN_FAILED"

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :pswitch_9
    const-string v1, "API_UNAVAILABLE"

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_a
    const-string v1, "INTERRUPTED"

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :pswitch_b
    const-string v1, "TIMEOUT"

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_c
    const-string v1, "CANCELED"

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_d
    const-string v1, "LICENSE_CHECK_FAILED"

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_e
    const-string v1, "DEVELOPER_ERROR"

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :pswitch_f
    const-string v1, "SERVICE_INVALID"

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_10
    const-string v1, "INTERNAL_ERROR"

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :pswitch_11
    const-string v1, "NETWORK_ERROR"

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :pswitch_12
    const-string v1, "RESOLUTION_REQUIRED"

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :pswitch_13
    const-string v1, "INVALID_ACCOUNT"

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_14
    const-string v1, "SIGN_IN_REQUIRED"

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :pswitch_15
    const-string v1, "SERVICE_DISABLED"

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :pswitch_16
    const-string v1, "SERVICE_VERSION_UPDATE_REQUIRED"

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :pswitch_17
    const-string v1, "SERVICE_MISSING"

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :pswitch_18
    const-string v1, "SUCCESS"

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :pswitch_19
    const-string v1, "UNKNOWN"

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_0
    const-string v1, "DRIVE_EXTERNAL_STORAGE_REQUIRED"

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_1
    const-string v1, "UNFINISHED"

    .line 116
    .line 117
    :goto_0
    const-string v2, "statusCode"

    .line 118
    .line 119
    invoke-static {v2, v1, v0}, Lgrx;->p(Ljava/lang/String;Ljava/lang/Object;Ljava/util/List;)V

    .line 120
    .line 121
    .line 122
    iget-object v1, p0, Lhis;->d:Landroid/app/PendingIntent;

    .line 123
    .line 124
    const-string v2, "resolution"

    .line 125
    .line 126
    invoke-static {v2, v1, v0}, Lgrx;->p(Ljava/lang/String;Ljava/lang/Object;Ljava/util/List;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, p0, Lhis;->e:Ljava/lang/String;

    .line 130
    .line 131
    const-string v2, "message"

    .line 132
    .line 133
    invoke-static {v2, v1, v0}, Lgrx;->p(Ljava/lang/String;Ljava/lang/Object;Ljava/util/List;)V

    .line 134
    .line 135
    .line 136
    invoke-static {v0, p0}, Lgrx;->o(Ljava/util/List;Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch 0xd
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

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    .line 1
    invoke-static {p1}, Lhnd;->c(Landroid/os/Parcel;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    iget v2, p0, Lhis;->b:I

    .line 7
    .line 8
    invoke-static {p1, v1, v2}, Lhnd;->h(Landroid/os/Parcel;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    iget v2, p0, Lhis;->c:I

    .line 13
    .line 14
    invoke-static {p1, v1, v2}, Lhnd;->h(Landroid/os/Parcel;II)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    iget-object v2, p0, Lhis;->d:Landroid/app/PendingIntent;

    .line 19
    .line 20
    invoke-static {p1, v1, v2, p2}, Lhnd;->o(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 21
    .line 22
    .line 23
    const/4 p2, 0x4

    .line 24
    iget-object p0, p0, Lhis;->e:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {p1, p2, p0}, Lhnd;->p(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0}, Lhnd;->e(Landroid/os/Parcel;I)V

    .line 30
    .line 31
    .line 32
    return-void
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
