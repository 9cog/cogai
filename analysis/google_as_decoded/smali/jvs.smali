.class public final synthetic Ljvs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljvu;


# instance fields
.field public final synthetic a:Landroid/speech/RecognitionService$Callback;

.field public final synthetic b:Landroid/os/Bundle;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroid/speech/RecognitionService$Callback;Landroid/os/Bundle;I)V
    .locals 0

    .line 1
    iput p3, p0, Ljvs;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljvs;->a:Landroid/speech/RecognitionService$Callback;

    .line 7
    .line 8
    iput-object p2, p0, Ljvs;->b:Landroid/os/Bundle;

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
.method public final a()V
    .locals 2

    .line 1
    iget v0, p0, Ljvs;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_4

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_3

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x5

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Ljvs;->b:Landroid/os/Bundle;

    .line 21
    .line 22
    iget-object p0, p0, Ljvs;->a:Landroid/speech/RecognitionService$Callback;

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/speech/RecognitionService$Callback;->results(Landroid/os/Bundle;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget-object v0, p0, Ljvs;->b:Landroid/os/Bundle;

    .line 29
    .line 30
    iget-object p0, p0, Ljvs;->a:Landroid/speech/RecognitionService$Callback;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/speech/RecognitionService$Callback;->segmentResults(Landroid/os/Bundle;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v0, p0, Ljvs;->b:Landroid/os/Bundle;

    .line 37
    .line 38
    iget-object p0, p0, Ljvs;->a:Landroid/speech/RecognitionService$Callback;

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/speech/RecognitionService$Callback;->partialResults(Landroid/os/Bundle;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    iget-object v0, p0, Ljvs;->b:Landroid/os/Bundle;

    .line 45
    .line 46
    iget-object p0, p0, Ljvs;->a:Landroid/speech/RecognitionService$Callback;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroid/speech/RecognitionService$Callback;->partialResults(Landroid/os/Bundle;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    iget-object v0, p0, Ljvs;->b:Landroid/os/Bundle;

    .line 53
    .line 54
    iget-object p0, p0, Ljvs;->a:Landroid/speech/RecognitionService$Callback;

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroid/speech/RecognitionService$Callback;->readyForSpeech(Landroid/os/Bundle;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_4
    iget-object v0, p0, Ljvs;->b:Landroid/os/Bundle;

    .line 61
    .line 62
    iget-object p0, p0, Ljvs;->a:Landroid/speech/RecognitionService$Callback;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, Landroid/speech/RecognitionService$Callback;->languageDetection(Landroid/os/Bundle;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_5
    iget-object v0, p0, Ljvs;->b:Landroid/os/Bundle;

    .line 69
    .line 70
    iget-object p0, p0, Ljvs;->a:Landroid/speech/RecognitionService$Callback;

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroid/speech/RecognitionService$Callback;->partialResults(Landroid/os/Bundle;)V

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
.end method
