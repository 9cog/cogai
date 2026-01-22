.class final Lgnp;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field static final a:Lheb;

.field static final b:Lheb;

.field static final c:Lheb;

.field static final d:Lheb;

.field static final e:Lheb;

.field static final f:Lhee;

.field static final g:Lhee;

.field static final h:Lheg;

.field static final i:Lhee;

.field static final j:Lheg;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lheb;

    .line 7
    .line 8
    const-string v2, "Overview__enable_superpacks_download"

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lgnp;->a:Lheb;

    .line 14
    .line 15
    new-instance v1, Lheb;

    .line 16
    .line 17
    const-string v2, "Overview__enable_superpacks_pir_protocol"

    .line 18
    .line 19
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 20
    .line 21
    .line 22
    sput-object v1, Lgnp;->b:Lheb;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lheb;

    .line 30
    .line 31
    const-string v3, "Overview__enable_pir_download_constraints"

    .line 32
    .line 33
    invoke-direct {v2, v3, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 34
    .line 35
    .line 36
    sput-object v2, Lgnp;->c:Lheb;

    .line 37
    .line 38
    new-instance v1, Lheb;

    .line 39
    .line 40
    const-string v2, "Overview__enable_pir_clearcut_logging"

    .line 41
    .line 42
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 43
    .line 44
    .line 45
    sput-object v1, Lgnp;->d:Lheb;

    .line 46
    .line 47
    new-instance v1, Lheb;

    .line 48
    .line 49
    const-string v2, "Overview__enable_pir_westworld_logging"

    .line 50
    .line 51
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 52
    .line 53
    .line 54
    sput-object v1, Lgnp;->e:Lheb;

    .line 55
    .line 56
    const/4 v0, -0x1

    .line 57
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, Lhee;

    .line 62
    .line 63
    const-string v2, "TextClassifierWebrefDeploy__probe_slice_id"

    .line 64
    .line 65
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 66
    .line 67
    .line 68
    sput-object v1, Lgnp;->f:Lhee;

    .line 69
    .line 70
    const v0, 0x14188e5

    .line 71
    .line 72
    .line 73
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    new-instance v1, Lhee;

    .line 78
    .line 79
    const-string v2, "TextClassifierWebrefDeploy__template_table_superpacks_manifest_version_v2"

    .line 80
    .line 81
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 82
    .line 83
    .line 84
    sput-object v1, Lgnp;->g:Lhee;

    .line 85
    .line 86
    sget-object v0, Lgnm;->a:Ljava/lang/String;

    .line 87
    .line 88
    new-instance v1, Lheg;

    .line 89
    .line 90
    const-string v2, "TextClassifierWebrefDeploy__template_table_superpacks_manifest_url_template"

    .line 91
    .line 92
    invoke-direct {v1, v2, v0}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v1, Lgnp;->h:Lheg;

    .line 96
    .line 97
    const v0, 0x14136df

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    new-instance v1, Lhee;

    .line 105
    .line 106
    const-string v2, "TextClassifierWebrefDeploy__knowledge_graph_collections_table_superpacks_manifest_version"

    .line 107
    .line 108
    invoke-direct {v1, v2, v0}, Lhee;-><init>(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 109
    .line 110
    .line 111
    sput-object v1, Lgnp;->i:Lhee;

    .line 112
    .line 113
    new-instance v0, Lheg;

    .line 114
    .line 115
    const-string v1, "TextClassifierWebrefDeploy__knowledge_graph_collections_table_superpacks_manifest_url_template"

    .line 116
    .line 117
    const-string v2, "https://www.gstatic.com/matchmaker/kg_collections_table/%{VERSION}/superpacks_manifest.zip"

    .line 118
    .line 119
    invoke-direct {v0, v1, v2}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    sput-object v0, Lgnp;->j:Lheg;

    .line 123
    .line 124
    return-void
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
