.class public final synthetic Lj$/nio/file/attribute/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/nio/file/attribute/BasicFileAttributeView;


# instance fields
.field public final synthetic a:Lj$/nio/file/attribute/e;


# direct methods
.method private synthetic constructor <init>(Lj$/nio/file/attribute/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj$/nio/file/attribute/d;->a:Lj$/nio/file/attribute/e;

    return-void
.end method

.method public static synthetic a(Lj$/nio/file/attribute/e;)Ljava/nio/file/attribute/BasicFileAttributeView;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    instance-of v0, p0, Lj$/nio/file/attribute/c;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p0, Lj$/nio/file/attribute/c;

    .line 10
    .line 11
    iget-object p0, p0, Lj$/nio/file/attribute/c;->a:Ljava/nio/file/attribute/BasicFileAttributeView;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_1
    instance-of v0, p0, Lj$/nio/file/attribute/DosFileAttributeView;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    check-cast p0, Lj$/nio/file/attribute/DosFileAttributeView;

    .line 19
    .line 20
    invoke-static {p0}, Lj$/nio/file/attribute/i;->a(Lj$/nio/file/attribute/DosFileAttributeView;)Ljava/nio/file/attribute/DosFileAttributeView;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_2
    instance-of v0, p0, Lj$/nio/file/attribute/z;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    check-cast p0, Lj$/nio/file/attribute/z;

    .line 30
    .line 31
    iget-object p0, p0, Lj$/nio/file/attribute/z;->a:Ljava/nio/file/attribute/PosixFileAttributeView;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_3
    new-instance v0, Lj$/nio/file/attribute/d;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lj$/nio/file/attribute/d;-><init>(Lj$/nio/file/attribute/e;)V

    .line 37
    .line 38
    .line 39
    return-object v0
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
.end method


# virtual methods
.method public final synthetic equals(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lj$/nio/file/attribute/d;->a:Lj$/nio/file/attribute/e;

    instance-of v1, p1, Lj$/nio/file/attribute/d;

    if-eqz v1, :cond_0

    check-cast p1, Lj$/nio/file/attribute/d;

    iget-object p1, p1, Lj$/nio/file/attribute/d;->a:Lj$/nio/file/attribute/e;

    :cond_0
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final synthetic hashCode()I
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/d;->a:Lj$/nio/file/attribute/e;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public final synthetic name()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/d;->a:Lj$/nio/file/attribute/e;

    invoke-interface {v0}, Lj$/nio/file/attribute/FileAttributeView;->name()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic readAttributes()Ljava/nio/file/attribute/BasicFileAttributes;
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/d;->a:Lj$/nio/file/attribute/e;

    invoke-interface {v0}, Lj$/nio/file/attribute/e;->readAttributes()Lj$/nio/file/attribute/BasicFileAttributes;

    move-result-object v0

    invoke-static {v0}, Lj$/nio/file/attribute/g;->a(Lj$/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/attribute/BasicFileAttributes;

    move-result-object v0

    return-object v0
.end method

.method public final synthetic setTimes(Ljava/nio/file/attribute/FileTime;Ljava/nio/file/attribute/FileTime;Ljava/nio/file/attribute/FileTime;)V
    .locals 1

    iget-object v0, p0, Lj$/nio/file/attribute/d;->a:Lj$/nio/file/attribute/e;

    invoke-static {p1}, Lj$/nio/file/attribute/p;->b(Ljava/nio/file/attribute/FileTime;)Lj$/nio/file/attribute/x;

    move-result-object p1

    invoke-static {p2}, Lj$/nio/file/attribute/p;->b(Ljava/nio/file/attribute/FileTime;)Lj$/nio/file/attribute/x;

    move-result-object p2

    invoke-static {p3}, Lj$/nio/file/attribute/p;->b(Ljava/nio/file/attribute/FileTime;)Lj$/nio/file/attribute/x;

    move-result-object p3

    invoke-interface {v0, p1, p2, p3}, Lj$/nio/file/attribute/e;->a(Lj$/nio/file/attribute/x;Lj$/nio/file/attribute/x;Lj$/nio/file/attribute/x;)V

    return-void
.end method
