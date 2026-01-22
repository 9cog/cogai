.class public final synthetic Lbro;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lbro;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lbro;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lbro;->b:I

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService"

    .line 4
    .line 5
    const-string v2, "AiAiAugmentedAutofillService.java"

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    const-string v4, "AiAiAugmentedAutofillService"

    .line 11
    .line 12
    if-eq v0, v3, :cond_1

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-eq v0, v3, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lbro;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

    .line 18
    .line 19
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->b:Lnco;

    .line 20
    .line 21
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Lbow;

    .line 26
    .line 27
    invoke-interface {p0}, Lbow;->a()V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->a:Llph;

    .line 31
    .line 32
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Llpe;

    .line 37
    .line 38
    const-string v0, "onDisconnected"

    .line 39
    .line 40
    const/16 v3, 0x93

    .line 41
    .line 42
    invoke-interface {p0, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Llpe;

    .line 47
    .line 48
    const-string v0, "Disconnected AiAiAugmentedAutofillService."

    .line 49
    .line 50
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    iget-object p0, p0, Lbro;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->d:Leqg;

    .line 57
    .line 58
    const-string v1, "onConnected.runInAutofillExecutor"

    .line 59
    .line 60
    invoke-interface {v0, v4, v1}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v2, Lbro;

    .line 65
    .line 66
    const/4 v3, 0x0

    .line 67
    invoke-direct {v2, p0, v3}, Lbro;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;I)V

    .line 68
    .line 69
    .line 70
    invoke-interface {v0, v1, v2}, Leqg;->c(Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    iget-object p0, p0, Lbro;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

    .line 75
    .line 76
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->d:Leqg;

    .line 77
    .line 78
    const-string v1, "onDisconnected.runInAutofillExecutor"

    .line 79
    .line 80
    invoke-interface {v0, v4, v1}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    new-instance v2, Lbro;

    .line 85
    .line 86
    const/4 v3, 0x3

    .line 87
    invoke-direct {v2, p0, v3}, Lbro;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v0, v1, v2}, Leqg;->c(Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_2
    iget-object p0, p0, Lbro;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;

    .line 95
    .line 96
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->b:Lnco;

    .line 97
    .line 98
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lbow;

    .line 103
    .line 104
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->e:Lpac;

    .line 105
    .line 106
    invoke-interface {v0, p0}, Lbow;->d(Lpac;)V

    .line 107
    .line 108
    .line 109
    sget-object p0, Lcom/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService;->a:Llph;

    .line 110
    .line 111
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Llpe;

    .line 116
    .line 117
    const-string v0, "onConnected"

    .line 118
    .line 119
    const/16 v3, 0x85

    .line 120
    .line 121
    invoke-interface {p0, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    check-cast p0, Llpe;

    .line 126
    .line 127
    const-string v0, "Connected AiAiAugmentedAutofillService."

    .line 128
    .line 129
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    return-void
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
.end method
