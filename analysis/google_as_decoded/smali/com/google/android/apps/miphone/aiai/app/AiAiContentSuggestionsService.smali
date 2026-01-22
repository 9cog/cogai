.class public Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;
.super Lbss;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public b:Lnco;

.field public c:Lnco;

.field public d:Lnco;

.field public e:Leqg;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfls;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lbss;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method protected final dump(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->e:Leqg;

    .line 2
    .line 3
    const-string p3, "AiAiContentSuggestionsService"

    .line 4
    .line 5
    const-string v0, "dump"

    .line 6
    .line 7
    invoke-interface {p1, p3, v0}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance p3, Lbru;

    .line 11
    .line 12
    invoke-direct {p3, p0, p2}, Lbru;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;Ljava/io/PrintWriter;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, p3}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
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

.method public final onClassifyContentSelections(Landroid/app/contentsuggestions/ClassificationsRequest;Landroid/app/contentsuggestions/ContentSuggestionsManager$ClassificationsCallback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->e:Leqg;

    .line 2
    .line 3
    const-string v1, "AiAiContentSuggestionsService"

    .line 4
    .line 5
    const-string v2, "onClassifyContentSelections"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbrw;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, p2, v2}, Lbrw;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;Landroid/app/contentsuggestions/ClassificationsRequest;Landroid/app/contentsuggestions/ContentSuggestionsManager$ClassificationsCallback;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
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

.method public final onCreate()V
    .locals 4

    .line 1
    invoke-super {p0}, Lbss;->onCreate()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->a:Llph;

    .line 5
    .line 6
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Llpe;

    .line 11
    .line 12
    const-string v0, "onCreate"

    .line 13
    .line 14
    const/16 v1, 0x42

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService"

    .line 17
    .line 18
    const-string v3, "AiAiContentSuggestionsService.java"

    .line 19
    .line 20
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Llpe;

    .line 25
    .line 26
    const-string v0, "Created AiAiContentSuggestionsService."

    .line 27
    .line 28
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public final onNotifyInteraction(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->e:Leqg;

    .line 2
    .line 3
    const-string v1, "AiAiContentSuggestionsService"

    .line 4
    .line 5
    const-string v2, "onNotifyInteraction"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbrw;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v1, p0, p1, p2, v2}, Lbrw;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;Ljava/lang/String;Landroid/os/Bundle;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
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

.method public final onProcessContextImage(ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->e:Leqg;

    .line 2
    .line 3
    const-string v1, "AiAiContentSuggestionsService"

    .line 4
    .line 5
    const-string v2, "onProcessContextImage"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbrv;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, p2, p3}, Lbrv;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;ILandroid/graphics/Bitmap;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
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

.method public final onSuggestContentSelections(Landroid/app/contentsuggestions/SelectionsRequest;Landroid/app/contentsuggestions/ContentSuggestionsManager$SelectionsCallback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;->e:Leqg;

    .line 2
    .line 3
    const-string v1, "AiAiContentSuggestionsService"

    .line 4
    .line 5
    const-string v2, "onSuggestContentSelections"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbrw;

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    invoke-direct {v1, p0, p1, p2, v2}, Lbrw;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiContentSuggestionsService;Landroid/app/contentsuggestions/SelectionsRequest;Landroid/app/contentsuggestions/ContentSuggestionsManager$SelectionsCallback;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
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
