.class public final Lbtv;
.super Lbjp;
.source "PG"

# interfaces
.implements Lbtw;


# instance fields
.field final synthetic a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

.field private final b:Landroid/service/attention/AttentionService$AttentionCallback;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    const-string v0, "com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckCallback"

    invoke-direct {p0, v0}, Lbjp;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;Landroid/service/attention/AttentionService$AttentionCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lbtv;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

    const-string p1, "com.google.android.apps.miphone.aiai.attention.service.IAttentionCheckCallback"

    invoke-direct {p0, p1}, Lbjp;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lbtv;->b:Landroid/service/attention/AttentionService$AttentionCallback;

    return-void
.end method


# virtual methods
.method public final e(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lbtv;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->d:Lbtr;

    .line 4
    .line 5
    invoke-virtual {v0}, Lbtr;->f()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lbtv;->b:Landroid/service/attention/AttentionService$AttentionCallback;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/service/attention/AttentionService$AttentionCallback;->onFailure(I)V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final f(IJ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lbtv;->a:Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->d:Lbtr;

    .line 4
    .line 5
    invoke-virtual {v0}, Lbtr;->f()V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lbtv;->b:Landroid/service/attention/AttentionService$AttentionCallback;

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, p3}, Landroid/service/attention/AttentionService$AttentionCallback;->onSuccess(IJ)V

    .line 11
    .line 12
    .line 13
    return-void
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

.method protected final x(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 2

    .line 1
    const/4 p3, 0x1

    .line 2
    if-eq p1, p3, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lbtv;->e(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {p2}, Landroid/os/Parcel;->readLong()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    invoke-static {p2}, Lbjq;->b(Landroid/os/Parcel;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1, v0, v1}, Lbtv;->f(IJ)V

    .line 32
    .line 33
    .line 34
    :goto_0
    return p3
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
