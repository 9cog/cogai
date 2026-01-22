.class public final Lhla;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/res/ColorStateList;Landroid/content/res/Configuration;Landroid/content/res/Resources$Theme;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhla;->b:Ljava/lang/Object;

    iput-object p2, p0, Lhla;->c:Ljava/lang/Object;

    if-nez p3, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p3}, Landroid/content/res/Resources$Theme;->hashCode()I

    move-result p1

    :goto_0
    iput p1, p0, Lhla;->a:I

    return-void
.end method

.method public constructor <init>(Lhkh;ILhjr;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhla;->b:Ljava/lang/Object;

    iput p2, p0, Lhla;->a:I

    iput-object p3, p0, Lhla;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lkh;Lfg;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhla;->c:Ljava/lang/Object;

    iput-object p2, p0, Lhla;->b:Ljava/lang/Object;

    iput p3, p0, Lhla;->a:I

    return-void
.end method


# virtual methods
.method public final a()Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lhla;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lke;

    .line 4
    .line 5
    iget-object p0, p0, Lke;->e:Lje;

    .line 6
    .line 7
    return-object p0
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
.end method
