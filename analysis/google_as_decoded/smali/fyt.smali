.class final Lfyt;
.super Logp;
.source "PG"

# interfaces
.implements Lofi;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lfyt;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lfyt;->a:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 7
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
.method public final synthetic a()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lfyt;->b:I

    .line 2
    .line 3
    const-string v1, "format(...)"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eq v0, v3, :cond_1

    .line 10
    .line 11
    if-eq v0, v2, :cond_0

    .line 12
    .line 13
    sget-object v0, Lfyw;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p0, p0, Lfyt;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lfww;

    .line 18
    .line 19
    iget-object p0, p0, Lfww;->a:Lfvk;

    .line 20
    .line 21
    iget-object p0, p0, Lfvk;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {p0}, Lfye;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v0, "[%s] ConversationEntities Parse Failed!, skip processing d=[%s]"

    .line 36
    .line 37
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_0
    sget-object v0, Lfyw;->a:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v2, p0, Lfyt;->a:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v2, Lfww;

    .line 50
    .line 51
    iget-object v3, v2, Lfww;->h:Lfvv;

    .line 52
    .line 53
    iget-object v2, v2, Lfww;->b:Lfvu;

    .line 54
    .line 55
    iget-object v2, v2, Lfvu;->a:Ljava/lang/String;

    .line 56
    .line 57
    invoke-static {v2}, Lfye;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    iget-object p0, p0, Lfyt;->a:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast p0, Lfww;

    .line 64
    .line 65
    iget-object p0, p0, Lfww;->a:Lfvk;

    .line 66
    .line 67
    iget-object p0, p0, Lfvk;->a:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {p0}, Lfye;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    filled-new-array {v0, v3, v2, p0}, [Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    const/4 v0, 0x4

    .line 78
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    const-string v0, "[%s] fragment processing Starts: a=[%s] p=[%s] d=[%s]."

    .line 83
    .line 84
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_1
    sget-object v0, Lfyw;->a:Ljava/lang/String;

    .line 93
    .line 94
    iget-object p0, p0, Lfyt;->a:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p0, Lfyk;

    .line 97
    .line 98
    iget-object p0, p0, Lfyk;->a:Lfww;

    .line 99
    .line 100
    iget-object p0, p0, Lfww;->a:Lfvk;

    .line 101
    .line 102
    iget-object p0, p0, Lfvk;->a:Ljava/lang/String;

    .line 103
    .line 104
    invoke-static {p0}, Lfye;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-static {p0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    const-string v0, "[%s] fragments processed, dispatch completion event d=[%s]."

    .line 117
    .line 118
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-static {p0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    return-object p0

    .line 126
    :cond_2
    sget-object v0, Lfyw;->a:Ljava/lang/String;

    .line 127
    .line 128
    iget-object p0, p0, Lfyt;->a:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast p0, Lfww;

    .line 131
    .line 132
    iget-object p0, p0, Lfww;->a:Lfvk;

    .line 133
    .line 134
    iget-object p0, p0, Lfvk;->a:Ljava/lang/String;

    .line 135
    .line 136
    invoke-static {p0}, Lfye;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-static {p0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    const-string v0, "[%s] - Conversation Processing Skipped: Chronicle not available. d=[%s]"

    .line 149
    .line 150
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-static {p0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    return-object p0
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
