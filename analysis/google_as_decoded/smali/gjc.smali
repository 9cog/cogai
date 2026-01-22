.class public final synthetic Lgjc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgjc;->a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 5
    .line 6
    iput-object p2, p0, Lgjc;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Lgjc;->c:Z

    .line 9
    .line 10
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 2

    .line 1
    check-cast p1, Lijj;

    .line 2
    .line 3
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lgjc;->b:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->j(Lijj;Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lgjc;->a:Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;

    .line 15
    .line 16
    iget-boolean p0, p0, Lgjc;->c:Z

    .line 17
    .line 18
    invoke-virtual {v1, p1, v0, p0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/SpeechSuperpackDirGenerator;->h(Lijj;Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    new-instance p0, Ljsf;

    .line 22
    .line 23
    const/16 p1, 0xd

    .line 24
    .line 25
    const-string v0, "Pack currently unavailable from Superpacks"

    .line 26
    .line 27
    invoke-direct {p0, p1, v0}, Ljsf;-><init>(ILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    new-instance p0, Ljsf;

    .line 36
    .line 37
    const/16 p1, 0xc

    .line 38
    .line 39
    const-string v0, "No downloadable pack from Superpacks"

    .line 40
    .line 41
    invoke-direct {p0, p1, v0}, Ljsf;-><init>(ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    :goto_0
    return-object p0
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
