.class final Ljgf;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ljgf;

.field public static final b:Ljgf;


# instance fields
.field private final synthetic c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljgf;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljgf;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljgf;->b:Ljgf;

    .line 8
    .line 9
    new-instance v0, Ljgf;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Ljgf;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ljgf;->a:Ljgf;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljgf;->c:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget p0, p0, Ljgf;->c:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lmby;

    .line 6
    .line 7
    const-string p0, "$this$target"

    .line 8
    .line 9
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Ljbc;->a:Ljbc;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lmby;->e(Ljbc;)V

    .line 15
    .line 16
    .line 17
    const-string p0, "componentName"

    .line 18
    .line 19
    sget-object v0, Ljge;->p:Ljge;

    .line 20
    .line 21
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 22
    .line 23
    .line 24
    const-string p0, "autofillId"

    .line 25
    .line 26
    sget-object v0, Ljge;->q:Ljge;

    .line 27
    .line 28
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "eventType"

    .line 32
    .line 33
    sget-object v0, Ljge;->r:Ljge;

    .line 34
    .line 35
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 36
    .line 37
    .line 38
    const-string p0, "eventTimestampMs"

    .line 39
    .line 40
    sget-object v0, Ljge;->s:Ljge;

    .line 41
    .line 42
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 43
    .line 44
    .line 45
    const-string p0, "textOnScreen"

    .line 46
    .line 47
    sget-object v0, Ljge;->t:Ljge;

    .line 48
    .line 49
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 50
    .line 51
    .line 52
    const-string p0, "typedText"

    .line 53
    .line 54
    sget-object v0, Ljge;->u:Ljge;

    .line 55
    .line 56
    invoke-virtual {p1, p0, v0}, Lmby;->d(Ljava/lang/String;Loft;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Locn;->a:Locn;

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_0
    check-cast p1, Lnzn;

    .line 63
    .line 64
    const-string p0, "$this$flavoredPolicies"

    .line 65
    .line 66
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    const-string p0, "Track Autofill AnnotatorPipelineSetup annotators\' output data.\n\nALLOWED EGRESSES: Stays within PCC on-device.\nALLOWED USAGES: Autofill annotators."

    .line 70
    .line 71
    invoke-virtual {p1, p0}, Lnzn;->s(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    sget-object p0, Ljgb;->a:[Ljga;

    .line 75
    .line 76
    const/4 v0, 0x5

    .line 77
    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    check-cast p0, [Ljga;

    .line 82
    .line 83
    invoke-virtual {p1, p0}, Lnzn;->r([Ljga;)V

    .line 84
    .line 85
    .line 86
    sget-object p0, Ljbs;->a:Lizd;

    .line 87
    .line 88
    sget-object v0, Lj$/time/Duration;->ZERO:Lj$/time/Duration;

    .line 89
    .line 90
    const-string v1, "ZERO"

    .line 91
    .line 92
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sget-object v2, Ljge;->c:Ljge;

    .line 96
    .line 97
    invoke-virtual {p1, p0, v0, v2}, Lnzn;->t(Lizd;Lj$/time/Duration;Loft;)V

    .line 98
    .line 99
    .line 100
    sget-object p0, Ljca;->a:Lizd;

    .line 101
    .line 102
    sget-object v0, Lj$/time/Duration;->ZERO:Lj$/time/Duration;

    .line 103
    .line 104
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    sget-object v2, Ljge;->l:Ljge;

    .line 108
    .line 109
    invoke-virtual {p1, p0, v0, v2}, Lnzn;->t(Lizd;Lj$/time/Duration;Loft;)V

    .line 110
    .line 111
    .line 112
    sget-object p0, Ljcj;->a:Lizd;

    .line 113
    .line 114
    sget-object v0, Lj$/time/Duration;->ZERO:Lj$/time/Duration;

    .line 115
    .line 116
    invoke-static {v0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    sget-object v1, Ljgf;->b:Ljgf;

    .line 120
    .line 121
    invoke-virtual {p1, p0, v0, v1}, Lnzn;->t(Lizd;Lj$/time/Duration;Loft;)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Locn;->a:Locn;

    .line 125
    .line 126
    return-object p0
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
