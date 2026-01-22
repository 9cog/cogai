.class public final synthetic Lbsj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field private final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/Intent;Landroid/content/AttributionSource;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lbsj;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbsj;->a:Ljava/lang/Object;

    iput-object p2, p0, Lbsj;->b:Ljava/lang/Object;

    iput-object p3, p0, Lbsj;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Landroid/content/Intent;Landroid/speech/RecognitionService$Callback;I)V
    .locals 0

    .line 2
    iput p4, p0, Lbsj;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbsj;->c:Ljava/lang/Object;

    iput-object p2, p0, Lbsj;->b:Ljava/lang/Object;

    iput-object p3, p0, Lbsj;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Lbsj;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    check-cast p1, Lgim;

    .line 9
    .line 10
    iget-object v0, p0, Lbsj;->a:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v1, p0, Lbsj;->b:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object p0, p0, Lbsj;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Landroid/content/Context;

    .line 17
    .line 18
    check-cast v1, Landroid/content/Intent;

    .line 19
    .line 20
    check-cast v0, Landroid/speech/RecognitionService$Callback;

    .line 21
    .line 22
    invoke-interface {p1, p0, v1, v0}, Lgim;->f(Landroid/content/Context;Landroid/content/Intent;Landroid/speech/RecognitionService$Callback;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    check-cast p1, Lgim;

    .line 27
    .line 28
    iget-object v0, p0, Lbsj;->c:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->a:Llph;

    .line 31
    .line 32
    iget-object v1, p0, Lbsj;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Landroid/content/AttributionSource;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/content/AttributionSource;->getUid()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    iget-object p0, p0, Lbsj;->a:Ljava/lang/Object;

    .line 41
    .line 42
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast p0, Landroid/content/Intent;

    .line 47
    .line 48
    invoke-interface {p1, p0, v1, v0}, Lgim;->h(Landroid/content/Intent;ILj$/util/Optional;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    check-cast p1, Lgim;

    .line 53
    .line 54
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->a:Llph;

    .line 55
    .line 56
    iget-object v0, p0, Lbsj;->b:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Landroid/content/AttributionSource;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/content/AttributionSource;->getUid()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget-object v1, p0, Lbsj;->c:Ljava/lang/Object;

    .line 65
    .line 66
    iget-object p0, p0, Lbsj;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, Landroid/content/Intent;

    .line 69
    .line 70
    check-cast v1, Landroid/speech/RecognitionService$SupportCallback;

    .line 71
    .line 72
    invoke-interface {p1, p0, v0, v1}, Lgim;->d(Landroid/content/Intent;ILandroid/speech/RecognitionService$SupportCallback;)V

    .line 73
    .line 74
    .line 75
    return-void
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 2

    .line 1
    iget v0, p0, Lbsj;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
    .line 23
    .line 24
    .line 25
.end method
