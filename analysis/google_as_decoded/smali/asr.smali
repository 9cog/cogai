.class public final Lasr;
.super Lwn;
.source "PG"


# instance fields
.field public final a:Lyf;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lasr;-><init>([B)V

    return-void
.end method

.method public synthetic constructor <init>([B)V
    .locals 0

    .line 2
    new-instance p1, Lapp;

    invoke-direct {p1}, Lapp;-><init>()V

    invoke-direct {p0}, Lwn;-><init>()V

    iput-object p1, p0, Lasr;->a:Lyf;

    return-void
.end method
