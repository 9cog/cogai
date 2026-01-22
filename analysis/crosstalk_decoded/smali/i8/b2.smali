.class public final Li8/b2;
.super Ln8/q;
.source "SourceFile"

# interfaces
.implements Li8/l1;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln8/q;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public d()Li8/b2;
    .locals 0

    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    invoke-super {p0}, Ln8/s;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
